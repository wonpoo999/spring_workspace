package com.example.ledger.dto;

import jakarta.validation.constraints.*;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDate;

@Data
public class DepositWithdrawRequest {
    @NotNull
    private Long accountId;

    @NotNull @DecimalMin(value = "0.01")
    private BigDecimal amount;

    @NotNull
    private LocalDate txnDate;

    private String memo;
    private String counterparty;
}
