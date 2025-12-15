package com.example.banking_project.request;

import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDate;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CreditCardRequest {
    private Integer accountId;
    private String cardNumber;
    private String cvv;
    private LocalDate expiryDate;
    private String cardHolderName;
    private BigDecimal creditLimit;
    private BigDecimal availableCredit;
}
