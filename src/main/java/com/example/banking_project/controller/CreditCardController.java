package com.example.banking_project.controller;

import com.example.banking_project.entity.CreditCard;
import com.example.banking_project.request.CreditCardRequest;
import com.example.banking_project.response.APIResponse;
import com.example.banking_project.service.CreditCardService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/credit-cards")
@RequiredArgsConstructor
public class CreditCardController {
    
    private final CreditCardService creditCardService;

    @GetMapping("/{id}")
    public ResponseEntity<APIResponse> getCreditCardById(@PathVariable Integer id) {
        CreditCard creditCard = creditCardService.getCreditCardById(id);
        return ResponseEntity.ok(APIResponse.builder()
                .status(HttpStatus.OK.value())
                .data(creditCard)
                .build());
    }

    @PostMapping
    public ResponseEntity<APIResponse> createCreditCard(@RequestBody CreditCardRequest request) {
        CreditCard creditCard = creditCardService.createCreditCard(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(APIResponse.builder()
                .status(HttpStatus.CREATED.value())
                .data(creditCard)
                .build());
    }

    @PutMapping("/{id}")
    public ResponseEntity<APIResponse> updateCreditCard(@PathVariable Integer id, @RequestBody CreditCardRequest request) {
        CreditCard creditCard = creditCardService.updateCreditCard(id, request);
        return ResponseEntity.ok(APIResponse.builder()
                .status(HttpStatus.OK.value())
                .data(creditCard)
                .build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<APIResponse> deleteCreditCard(@PathVariable Integer id) {
        creditCardService.deleteCreditCard(id);
        return ResponseEntity.ok(APIResponse.builder()
                .status(HttpStatus.OK.value())
                .message("Credit card deleted successfully")
                .build());
    }
}
