package com.example.banking_project.response;

import lombok.*;

import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class AIChatResponse {
    private String response;
    private String conversationId;
    private LocalDateTime timestamp;
    private String model;
}
