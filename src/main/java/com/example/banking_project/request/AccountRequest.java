package com.example.banking_project.request;

import com.example.banking_project.enumClass.AccountType;
import lombok.*;

import java.math.BigDecimal;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class AccountRequest {
    private Integer customerId;
    private AccountType type;
    private BigDecimal balance;
}
