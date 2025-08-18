package com.example.ledger.repo;

import com.example.ledger.domain.Direction;
import com.example.ledger.domain.Txn;
import com.example.ledger.domain.Account;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

public interface TxnRepository extends JpaRepository<Txn, Long> {
    List<Txn> findByTxnDateBetween(LocalDate from, LocalDate to);

    @Query("select coalesce(sum(case when t.direction = 'IN' then t.amount else 0 end), 0) - " +
           "coalesce(sum(case when t.direction = 'OUT' then t.amount else 0 end), 0) from Txn t where t.txnDate <= :to")
    BigDecimal balanceUntil(@Param("to") LocalDate to);

    List<Txn> findByAccountAndTxnDateBetween(Account account, LocalDate from, LocalDate to);

    @Query("select coalesce(sum(t.amount),0) from Txn t where t.direction = :dir and t.txnDate between :from and :to")
    BigDecimal sumByDirectionBetween(@Param("dir") Direction dir,
                                     @Param("from") LocalDate from,
                                     @Param("to") LocalDate to);
}
