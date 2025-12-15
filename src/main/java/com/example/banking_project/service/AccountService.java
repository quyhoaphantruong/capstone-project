package com.example.banking_project.service;

import com.example.banking_project.entity.Account;
import com.example.banking_project.request.AccountRequest;

public interface AccountService {
    Account getAccountById(Integer id);
    Account createAccount(AccountRequest request);
    void deleteAccount(Integer id);
}
