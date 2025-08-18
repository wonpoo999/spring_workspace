package com.example.ledger.service;

import com.example.ledger.domain.*;
import com.example.ledger.repo.AccountRepository;
import com.example.ledger.repo.MonthCloseRepository;
import com.example.ledger.repo.TxnRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.*;
import java.time.temporal.TemporalAdjusters;

@Service
@RequiredArgsConstructor
@Slf4j
public class LedgerService {
    private final AccountRepository accountRepo;
    private final TxnRepository txnRepo;
    private final MonthCloseRepository closeRepo;
    private final ExcelReportService excelReportService;

    @Transactional
    public Account createAccount(String name, String number, AccountType type){
        return accountRepo.save(Account.builder().name(name).number(number).type(type).build());
    }

    @Transactional
    public Txn deposit(Long accountId, BigDecimal amount, LocalDate date, String memo, String cp){
        Account acc = accountRepo.findById(accountId).orElseThrow();
        Txn t = Txn.builder()
                .account(acc)
                .txnDate(date)
                .direction(Direction.IN)
                .amount(amount.setScale(2))
                .memo(memo)
                .counterparty(cp)
                .createdAt(OffsetDateTime.now(ZoneId.of("Asia/Seoul")))
                .build();
        return txnRepo.save(t);
    }

    @Transactional
    public Txn withdraw(Long accountId, BigDecimal amount, LocalDate date, String memo, String cp){
        Account acc = accountRepo.findById(accountId).orElseThrow();
        Txn t = Txn.builder()
                .account(acc)
                .txnDate(date)
                .direction(Direction.OUT)
                .amount(amount.setScale(2))
                .memo(memo)
                .counterparty(cp)
                .createdAt(OffsetDateTime.now(ZoneId.of("Asia/Seoul")))
                .build();
        return txnRepo.save(t);
    }

    @Transactional
    public void transfer(Long fromId, Long toId, BigDecimal amount, LocalDate date, String memo){
        if(fromId.equals(toId)) throw new IllegalArgumentException("from/to 동일");
        withdraw(fromId, amount, date, memo, "transfer-out");
        deposit(toId, amount, date, memo, "transfer-in");
    }

    @Transactional
    public MonthClose closeMonth(int year, int month){
        LocalDate from = LocalDate.of(year, month, 1);
        LocalDate to = from.with(TemporalAdjusters.lastDayOfMonth());

        closeRepo.findByYearAndMonth(year, month).ifPresent(mc -> {
            throw new IllegalStateException("이미 마감됨: " + year + "-" + month);
        });

        BigDecimal totalIn = txnRepo.sumByDirectionBetween(Direction.IN, from, to);
        BigDecimal totalOut = txnRepo.sumByDirectionBetween(Direction.OUT, from, to);
        BigDecimal closingBalance = txnRepo.balanceUntil(to);

        String path = excelReportService.createMonthReport(year, month, from, to);

        MonthClose saved = closeRepo.save(MonthClose.builder()
                .year(year)
                .month(month)
                .totalIn(totalIn)
                .totalOut(totalOut)
                .closingBalance(closingBalance)
                .reportPath(path)
                .fromDate(from)
                .toDate(to)
                .closedAt(OffsetDateTime.now(ZoneOffset.ofHours(9)))
                .build());

        log.info("월마감 완료: {}-{}, in={}, out={}, closing={}, report={}", year, month, totalIn, totalOut, closingBalance, path);
        return saved;
    }
}
