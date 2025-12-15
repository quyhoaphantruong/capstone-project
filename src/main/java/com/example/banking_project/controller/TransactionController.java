package com.example.banking_project.controller;

import com.example.banking_project.entity.Transaction;
import com.example.banking_project.request.TransactionRequest;
import com.example.banking_project.response.APIResponse;
import com.example.banking_project.service.TransactionService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/transactions")
@RequiredArgsConstructor
public class TransactionController {
    
    private final TransactionService transactionService;

    @GetMapping("/{id}")
    public ResponseEntity<APIResponse> getTransactionById(@PathVariable Integer id) {
        Transaction transaction = transactionService.getTransactionById(id);
        return ResponseEntity.ok(APIResponse.builder()
                .status(HttpStatus.OK.value())
                .data(transaction)
                .build());
    }

    @GetMapping("/account/{accountId}")
    public ResponseEntity<APIResponse> getTransactionsByAccountId(@PathVariable Integer accountId) {
        List<Transaction> transactions = transactionService.getTransactionsByAccountId(accountId);
        return ResponseEntity.ok(APIResponse.builder()
                .status(HttpStatus.OK.value())
                .data(transactions)
                .build());
    }

    @PostMapping
    public ResponseEntity<APIResponse> createTransaction(@RequestBody TransactionRequest request) {
        Transaction transaction = transactionService.createTransaction(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(APIResponse.builder()
                .status(HttpStatus.CREATED.value())
                .data(transaction)
                .build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<APIResponse> deleteTransaction(@PathVariable Integer id) {
        transactionService.deleteTransaction(id);
        return ResponseEntity.ok(APIResponse.builder()
                .status(HttpStatus.OK.value())
                .message("Transaction deleted successfully")
                .build());
    }
}
