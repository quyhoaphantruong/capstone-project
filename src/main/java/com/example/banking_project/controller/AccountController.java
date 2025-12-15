package com.example.banking_project.controller;

import com.example.banking_project.entity.Account;
import com.example.banking_project.request.AccountRequest;
import com.example.banking_project.response.APIResponse;
import com.example.banking_project.service.AccountService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/accounts")
@RequiredArgsConstructor
public class AccountController {
    
    private final AccountService accountService;

    @GetMapping("/{id}")
    public ResponseEntity<APIResponse> getAccountById(@PathVariable Integer id) {
        Account account = accountService.getAccountById(id);
        return ResponseEntity.ok(APIResponse.builder()
                .status(HttpStatus.OK.value())
                .data(account)
                .build());
    }

    @PostMapping
    public ResponseEntity<APIResponse> createAccount(@RequestBody AccountRequest request) {
        Account account = accountService.createAccount(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(APIResponse.builder()
                .status(HttpStatus.CREATED.value())
                .data(account)
                .build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<APIResponse> deleteAccount(@PathVariable Integer id) {
        accountService.deleteAccount(id);
        return ResponseEntity.ok(APIResponse.builder()
                .status(HttpStatus.OK.value())
                .message("Account deleted successfully")
                .build());
    }
}
