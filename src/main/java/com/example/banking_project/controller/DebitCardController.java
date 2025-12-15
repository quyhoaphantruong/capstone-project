package com.example.banking_project.controller;

import com.example.banking_project.entity.DebitCard;
import com.example.banking_project.request.DebitCardRequest;
import com.example.banking_project.response.APIResponse;
import com.example.banking_project.service.DebitCardService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/debit-cards")
@RequiredArgsConstructor
public class DebitCardController {
    
    private final DebitCardService debitCardService;

    @GetMapping("/{id}")
    public ResponseEntity<APIResponse> getDebitCardById(@PathVariable Integer id) {
        DebitCard debitCard = debitCardService.getDebitCardById(id);
        return ResponseEntity.ok(APIResponse.builder()
                .status(HttpStatus.OK.value())
                .data(debitCard)
                .build());
    }

    @PostMapping
    public ResponseEntity<APIResponse> createDebitCard(@RequestBody DebitCardRequest request) {
        DebitCard debitCard = debitCardService.createDebitCard(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(APIResponse.builder()
                .status(HttpStatus.CREATED.value())
                .data(debitCard)
                .build());
    }

    @PutMapping("/{id}")
    public ResponseEntity<APIResponse> updateDebitCard(@PathVariable Integer id, @RequestBody DebitCardRequest request) {
        DebitCard debitCard = debitCardService.updateDebitCard(id, request);
        return ResponseEntity.ok(APIResponse.builder()
                .status(HttpStatus.OK.value())
                .data(debitCard)
                .build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<APIResponse> deleteDebitCard(@PathVariable Integer id) {
        debitCardService.deleteDebitCard(id);
        return ResponseEntity.ok(APIResponse.builder()
                .status(HttpStatus.OK.value())
                .message("Debit card deleted successfully")
                .build());
    }
}
