package com.example.banking_project.service.impl;

import com.example.banking_project.entity.Account;
import com.example.banking_project.entity.Customer;
import com.example.banking_project.repository.AccountRepository;
import com.example.banking_project.repository.CustomerRepository;
import com.example.banking_project.request.AccountRequest;
import com.example.banking_project.service.AccountService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;

@Service
@RequiredArgsConstructor
public class AccountServiceImpl implements AccountService {
    
    private final AccountRepository accountRepository;
    private final CustomerRepository customerRepository;

    @Override
    public Account getAccountById(Integer id) {
        return accountRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Account not found with id: " + id));
    }

    @Override
    @Transactional
    public Account createAccount(AccountRequest request) {
        Customer customer = customerRepository.findById(request.getCustomerId())
                .orElseThrow(() -> new RuntimeException("Customer not found with id: " + request.getCustomerId()));

        Account account = Account.builder()
                .type(request.getType())
                .balance(request.getBalance() != null ? request.getBalance() : BigDecimal.ZERO)
                .customer(customer)
                .build();

        return accountRepository.save(account);
    }

    @Override
    @Transactional
    public void deleteAccount(Integer id) {
        Account account = getAccountById(id);
        accountRepository.delete(account);
    }
}
