package com.example.banking_project.request;

import lombok.*;

import java.time.LocalDate;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class DebitCardRequest {
    private Integer accountId;
    private String cardNumber;
    private String cvv;
    private LocalDate expiryDate;
    private String cardHolderName;
}
