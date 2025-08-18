package com.example.ledger.web;

import com.example.ledger.domain.MonthClose;
import com.example.ledger.dto.CloseRequest;
import com.example.ledger.repo.MonthCloseRepository;
import com.example.ledger.service.LedgerService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.web.bind.annotation.*;

import java.time.YearMonth;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/close")
public class CloseController {
    private final LedgerService ledgerService;
    private final MonthCloseRepository closeRepository;

    @PostMapping
    public ResponseEntity<MonthClose> close(@RequestBody @Valid CloseRequest req){
        MonthClose mc = ledgerService.closeMonth(req.getYear(), req.getMonth());
        return ResponseEntity.ok(mc);
    }

    // 마지막 날 23:30 자동 마감(Asia/Seoul)
    @Scheduled(cron = "0 30 23 L * *", zone = "Asia/Seoul")
    public void autoClose(){
        YearMonth ym = YearMonth.now();
        ledgerService.closeMonth(ym.getYear(), ym.getMonthValue());
    }

    @GetMapping("/{year}-{month}")
    public ResponseEntity<?> get(@PathVariable int year, @PathVariable int month){
        return ResponseEntity.of(closeRepository.findByYearAndMonth(year, month));
    }
}
