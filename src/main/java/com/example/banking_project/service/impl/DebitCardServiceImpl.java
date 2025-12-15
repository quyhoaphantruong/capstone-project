package com.example.banking_project.service.impl;

import com.example.banking_project.entity.Account;
import com.example.banking_project.entity.DebitCard;
import com.example.banking_project.repository.AccountRepository;
import com.example.banking_project.repository.DebitCardRepository;
import com.example.banking_project.request.DebitCardRequest;
import com.example.banking_project.service.DebitCardService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class DebitCardServiceImpl implements DebitCardService {
    
    private final DebitCardRepository debitCardRepository;
    private final AccountRepository accountRepository;

    @Override
    public DebitCard getDebitCardById(Integer id) {
        return debitCardRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Debit card not found with id: " + id));
    }

    @Override
    @Transactional
    public DebitCard createDebitCard(DebitCardRequest request) {
        Account account = accountRepository.findById(request.getAccountId())
                .orElseThrow(() -> new RuntimeException("Account not found with id: " + request.getAccountId()));

        DebitCard debitCard = DebitCard.builder()
                .cardNumber(request.getCardNumber())
                .expiryDate(request.getExpiryDate())
                .account(account)
                .build();

        return debitCardRepository.save(debitCard);
    }

    @Override
    @Transactional
    public DebitCard updateDebitCard(Integer id, DebitCardRequest request) {
        DebitCard debitCard = getDebitCardById(id);

        if (request.getCardNumber() != null) {
            debitCard.setCardNumber(request.getCardNumber());
        }
        if (request.getExpiryDate() != null) {
            debitCard.setExpiryDate(request.getExpiryDate());
        }

        return debitCardRepository.save(debitCard);
    }

    @Override
    @Transactional
    public void deleteDebitCard(Integer id) {
        DebitCard debitCard = getDebitCardById(id);
        debitCardRepository.delete(debitCard);
    }
}
