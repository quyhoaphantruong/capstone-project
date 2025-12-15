package com.example.banking_project.request;

import com.example.banking_project.enumClass.TransactionType;
import lombok.*;

import java.math.BigDecimal;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class TransactionRequest {
    private Integer accountId;
    private TransactionType type;
    private BigDecimal amount;
    private String description;
}
