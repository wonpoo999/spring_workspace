package com.example.ledger.web;

import com.example.ledger.domain.Txn;
import com.example.ledger.dto.DepositWithdrawRequest;
import com.example.ledger.dto.TransferRequest;
import com.example.ledger.repo.TxnRepository;
import com.example.ledger.service.LedgerService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/txns")
public class TxnController {
    private final LedgerService ledgerService;
    private final TxnRepository txnRepository;

    @PostMapping("/deposit")
    public ResponseEntity<Txn> deposit(@RequestBody @Valid DepositWithdrawRequest req){
        return ResponseEntity.ok(
                ledgerService.deposit(req.getAccountId(), req.getAmount(), req.getTxnDate(), req.getMemo(), req.getCounterparty())
        );
    }

    @PostMapping("/withdraw")
    public ResponseEntity<Txn> withdraw(@RequestBody @Valid DepositWithdrawRequest req){
        return ResponseEntity.ok(
                ledgerService.withdraw(req.getAccountId(), req.getAmount(), req.getTxnDate(), req.getMemo(), req.getCounterparty())
        );
    }

    @PostMapping("/transfer")
    public ResponseEntity<Void> transfer(@RequestBody @Valid TransferRequest req){
        ledgerService.transfer(req.getFromAccountId(), req.getToAccountId(), req.getAmount(), req.getTxnDate(), req.getMemo());
        return ResponseEntity.ok().build();
    }

    @GetMapping
    public Object listAll(){
        return txnRepository.findAll();
    }
}
