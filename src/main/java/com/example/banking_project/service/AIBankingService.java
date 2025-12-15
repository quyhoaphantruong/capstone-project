package com.example.banking_project.service;

import com.example.banking_project.request.AIChatRequest;
import com.example.banking_project.response.AIChatResponse;

public interface AIBankingService {
    AIChatResponse chat(AIChatRequest request);
}
