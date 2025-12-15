package com.example.banking_project.service.impl;

import com.example.banking_project.entity.Account;
import com.example.banking_project.entity.CreditCard;
import com.example.banking_project.repository.AccountRepository;
import com.example.banking_project.repository.CreditCardRepository;
import com.example.banking_project.request.CreditCardRequest;
import com.example.banking_project.service.CreditCardService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class CreditCardServiceImpl implements CreditCardService {
    
    private final CreditCardRepository creditCardRepository;
    private final AccountRepository accountRepository;

    @Override
    public CreditCard getCreditCardById(Integer id) {
        return creditCardRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Credit card not found with id: " + id));
    }

    @Override
    @Transactional
    public CreditCard createCreditCard(CreditCardRequest request) {
        Account account = accountRepository.findById(request.getAccountId())
                .orElseThrow(() -> new RuntimeException("Account not found with id: " + request.getAccountId()));

        CreditCard creditCard = CreditCard.builder()
                .cardNumber(request.getCardNumber())
                .expiryDate(request.getExpiryDate())
                .cardHolderName(request.getCardHolderName())
                .creditLimit(request.getCreditLimit())
                .availableCredit(request.getCreditLimit())
                .account(account)
                .build();

        return creditCardRepository.save(creditCard);
    }

    @Override
    @Transactional
    public CreditCard updateCreditCard(Integer id, CreditCardRequest request) {
        CreditCard creditCard = getCreditCardById(id);

        if (request.getCardNumber() != null) {
            creditCard.setCardNumber(request.getCardNumber());
        }
        if (request.getExpiryDate() != null) {
            creditCard.setExpiryDate(request.getExpiryDate());
        }
        if (request.getCardHolderName() != null) {
            creditCard.setCardHolderName(request.getCardHolderName());
        }
        if (request.getCreditLimit() != null) {
            creditCard.setCreditLimit(request.getCreditLimit());
        }
        if (request.getAvailableCredit() != null) {
            creditCard.setAvailableCredit(request.getAvailableCredit());
        }

        return creditCardRepository.save(creditCard);
    }

    @Override
    @Transactional
    public void deleteCreditCard(Integer id) {
        CreditCard creditCard = getCreditCardById(id);
        creditCardRepository.delete(creditCard);
    }
}
