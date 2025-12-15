package com.example.banking_project.service.impl;

import com.example.banking_project.entity.Account;
import com.example.banking_project.entity.Transaction;
import com.example.banking_project.repository.AccountRepository;
import com.example.banking_project.repository.TransactionRepository;
import com.example.banking_project.request.TransactionRequest;
import com.example.banking_project.service.TransactionService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class TransactionServiceImpl implements TransactionService {
    
    private final TransactionRepository transactionRepository;
    private final AccountRepository accountRepository;

    @Override
    public Transaction getTransactionById(Integer id) {
        return transactionRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Transaction not found with id: " + id));
    }

    @Override
    public List<Transaction> getTransactionsByAccountId(Integer accountId) {
        return transactionRepository.findByAccountId(accountId);
    }

    @Override
    @Transactional
    public Transaction createTransaction(TransactionRequest request) {
        Account account = accountRepository.findById(request.getAccountId())
                .orElseThrow(() -> new RuntimeException("Account not found with id: " + request.getAccountId()));

        Transaction transaction = Transaction.builder()
                .type(request.getType())
                .amount(request.getAmount())
                .transactionDate(LocalDateTime.now())
                .description(request.getDescription())
                .account(account)
                .build();

        return transactionRepository.save(transaction);
    }

    @Override
    @Transactional
    public void deleteTransaction(Integer id) {
        Transaction transaction = getTransactionById(id);
        transactionRepository.delete(transaction);
    }
}
