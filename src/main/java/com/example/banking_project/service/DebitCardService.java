package com.example.banking_project.service;

import com.example.banking_project.entity.DebitCard;
import com.example.banking_project.request.DebitCardRequest;

public interface DebitCardService {
    DebitCard getDebitCardById(Integer id);
    DebitCard createDebitCard(DebitCardRequest request);
    DebitCard updateDebitCard(Integer id, DebitCardRequest request);
    void deleteDebitCard(Integer id);
}
