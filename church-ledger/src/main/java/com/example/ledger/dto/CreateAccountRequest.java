package com.example.ledger.dto;

import com.example.ledger.domain.AccountType;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class CreateAccountRequest {
    @NotBlank
    private String name;
    private String number;
    @NotNull
    private AccountType type;
}
