package com.example.ledger.domain;

import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.OffsetDateTime;

@Entity
@Getter @Setter
@NoArgsConstructor @AllArgsConstructor @Builder
@Table(uniqueConstraints = @UniqueConstraint(name = "uk_month", columnNames = {"year", "month"}))
public class MonthClose {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private int year;

    @Column(nullable = false)
    private int month;            // 1~12

    @Column(nullable = false, precision = 19, scale = 2)
    private BigDecimal totalIn;

    @Column(nullable = false, precision = 19, scale = 2)
    private BigDecimal totalOut;

    @Column(nullable = false, precision = 19, scale = 2)
    private BigDecimal closingBalance; // 월말 잔액(전체 합)

    private String reportPath;   // 생성된 엑셀 리포트 경로

    @Column(nullable = false)
    private OffsetDateTime closedAt;

    private LocalDate fromDate;  // 월초
    private LocalDate toDate;    // 월말
}
