package com.example.banking_project.controller;

import com.example.banking_project.request.AIChatRequest;
import com.example.banking_project.response.AIChatResponse;
import com.example.banking_project.response.APIResponse;
import com.example.banking_project.service.AIBankingService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/ai")
@RequiredArgsConstructor
public class AIController {
    
    private final AIBankingService aiBankingService;

    @PostMapping("/chat")
    public ResponseEntity<APIResponse> chat(@RequestBody AIChatRequest request) {
        AIChatResponse chatResponse = aiBankingService.chat(request);
        return ResponseEntity.ok(APIResponse.builder()
                .status(HttpStatus.OK.value())
                .data(chatResponse)
                .build());
    }
}
