package com.example.banking_project.service;

import com.example.banking_project.entity.CreditCard;
import com.example.banking_project.request.CreditCardRequest;

public interface CreditCardService {
    CreditCard getCreditCardById(Integer id);
    CreditCard createCreditCard(CreditCardRequest request);
    CreditCard updateCreditCard(Integer id, CreditCardRequest request);
    void deleteCreditCard(Integer id);
}
