package com.example.ledger.domain;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Getter @Setter
@NoArgsConstructor @AllArgsConstructor @Builder
public class Account {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true)
    private String name;              // 계정명 (예: 우리은행-일반, 전도금)

    private String number;            // 계좌번호(선택)

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private AccountType type;
}
