package com.example.ledger.domain;

import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.OffsetDateTime;

@Entity
@Getter @Setter
@NoArgsConstructor @AllArgsConstructor @Builder
@Table(indexes = {
        @Index(name = "idx_txn_date", columnList = "txnDate"),
        @Index(name = "idx_txn_account", columnList = "account_id")
})
public class Txn {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(optional = false, fetch = FetchType.LAZY)
    private Account account;

    @Column(nullable = false)
    private LocalDate txnDate;        // 거래일자

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private Direction direction;      // IN/OUT

    @Column(nullable = false, precision = 19, scale = 2)
    private BigDecimal amount;        // 금액

    @Column(length = 200)
    private String memo;

    @Column(length = 100)
    private String counterparty;      // 거래처/상대방

    @Column(nullable = false)
    private OffsetDateTime createdAt; // 생성 시각
}
