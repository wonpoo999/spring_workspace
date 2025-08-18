package com.example.ledger.repo;

import com.example.ledger.domain.MonthClose;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface MonthCloseRepository extends JpaRepository<MonthClose, Long> {
    Optional<MonthClose> findByYearAndMonth(int year, int month);
}
