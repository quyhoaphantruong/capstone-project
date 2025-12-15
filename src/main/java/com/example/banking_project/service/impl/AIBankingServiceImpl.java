package com.example.banking_project.service.impl;

import com.example.banking_project.entity.Account;
import com.example.banking_project.entity.Customer;
import com.example.banking_project.entity.Transaction;
import com.example.banking_project.repository.AccountRepository;
import com.example.banking_project.repository.CustomerRepository;
import com.example.banking_project.repository.TransactionRepository;
import com.example.banking_project.request.AIChatRequest;
import com.example.banking_project.response.AIChatResponse;
import com.example.banking_project.service.AIBankingService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.ai.chat.model.ChatModel;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
@Slf4j
public class AIBankingServiceImpl implements AIBankingService {

    private final CustomerRepository customerRepository;
    private final AccountRepository accountRepository;
    private final TransactionRepository transactionRepository;
    private final ChatModel chatModel;

    @Value("${spring.ai.openai.chat.options.model}")
    private String modelName;

    private String generateContent(String promptText) {
        try {
            return chatModel.call(promptText);
        } catch (Exception e) {
            log.error("Error calling Groq AI", e);
            return "I apologize, but I am currently unable to process your request due to a technical issue. Error: " + e.getMessage();
        }
    }

    private String buildCustomerContext(Integer customerId) {
        try {
            Customer customer = customerRepository.findById(customerId).orElse(null);
            if (customer == null) {
                return "No customer data found.";
            }

            StringBuilder context = new StringBuilder();
            context.append(String.format("Customer: %s %s%n", 
                customer.getFirstName(), customer.getLastName()));
            context.append(String.format("Phone: %s%n", customer.getPhoneNumber()));

            List<Account> accounts = accountRepository.findAll().stream()
                .filter(acc -> acc.getCustomer().getId().equals(customerId))
                .toList();

            if (!accounts.isEmpty()) {
                context.append("\nAccounts:\n");
                for (Account account : accounts) {
                    context.append(String.format("- %s Account (ID: %d): Balance $%.2f%n",
                        account.getType(), account.getId(), account.getBalance()));

                    List<Transaction> recentTransactions = transactionRepository.findByAccountId(account.getId())
                        .stream()
                        .limit(5)
                        .toList();

                    if (!recentTransactions.isEmpty()) {
                        context.append("  Recent Transactions:\n");
                        for (Transaction txn : recentTransactions) {
                            context.append(String.format("    * %s: $%.2f - %s (%s)%n",
                                txn.getType(), txn.getAmount(), 
                                txn.getDescription() != null ? txn.getDescription() : "No description",
                                txn.getTransactionDate()));
                        }
                    }
                }
            } else {
                context.append("\nNo accounts found for this customer.");
            }

            return context.toString();
        } catch (Exception e) {
            log.error("Error building customer context", e);
            return "Error retrieving customer data.";
        }
    }

    @Override
    public AIChatResponse chat(AIChatRequest request) {
        log.info("Processing AI chat request: {}", request.getMessage());
        
        String context = "";
        if (request.getCustomerId() != null) {
            context = buildCustomerContext(request.getCustomerId());
        }
        
        String promptText = String.format("""
            You are SmartBank AI Assistant.
            
            Current Customer Data:
            %s
            
            User Question: %s
            
            Instructions:
            1. Use the provided Customer Data to answer questions about balances, accounts, and transactions.
            2. If the user asks about a specific transaction shown in the context, provide details.
            3. If the user asks for information NOT in the context, politely say you don't have that record.
            4. Keep responses concise (under 3 sentences) and friendly.
            """, context, request.getMessage());
        
        String aiResponse = generateContent(promptText);
        
        return AIChatResponse.builder()
                .response(aiResponse)
                .conversationId(UUID.randomUUID().toString())
                .timestamp(LocalDateTime.now())
                .model(modelName)
                .build();
    }
}
