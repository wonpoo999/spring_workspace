package com.example.ledger.web;

import com.example.ledger.domain.Account;
import com.example.ledger.domain.AccountType;
import com.example.ledger.dto.CreateAccountRequest;
import com.example.ledger.repo.AccountRepository;
import com.example.ledger.service.LedgerService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/accounts")
public class AccountController {
    private final LedgerService ledgerService;
    private final AccountRepository accountRepository;

    @PostMapping
    public ResponseEntity<Account> create(@RequestBody @Valid CreateAccountRequest req){
        Account saved = ledgerService.createAccount(req.getName(), req.getNumber(), req.getType());
        return ResponseEntity.ok(saved);
    }

    @GetMapping
    public List<Account> list(){
        return accountRepository.findAll();
    }

    @PostMapping("/quick-offering")
    public ResponseEntity<Account> quickOfferingAccount(){
        return ResponseEntity.ok(
            accountRepository.findByName("전도금").orElseGet(
                () -> ledgerService.createAccount("전도금", null, AccountType.OFFERING)
            )
        );
    }
}
