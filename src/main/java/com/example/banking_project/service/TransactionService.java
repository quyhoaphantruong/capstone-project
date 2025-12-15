package com.example.banking_project.service;

import com.example.banking_project.entity.Transaction;
import com.example.banking_project.request.TransactionRequest;

import java.util.List;

public interface TransactionService {
    Transaction getTransactionById(Integer id);
    List<Transaction> getTransactionsByAccountId(Integer accountId);
    Transaction createTransaction(TransactionRequest request);
    void deleteTransaction(Integer id);
}
