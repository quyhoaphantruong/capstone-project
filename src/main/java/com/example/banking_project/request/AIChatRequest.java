package com.example.banking_project.request;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class AIChatRequest {
    private String message;
    private Integer customerId;
}
