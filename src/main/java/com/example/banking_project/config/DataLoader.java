package com.example.banking_project.config;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.CommandLineRunner;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Component
@RequiredArgsConstructor
@Slf4j
public class DataLoader implements CommandLineRunner {

    private final JdbcTemplate jdbcTemplate;
    private final PasswordEncoder passwordEncoder;

    @Override
    public void run(String... args) {
        log.info("Starting data initialization...");
        loadMockData();
        log.info("Data initialization completed!");
    }

    private void loadMockData() {
        // Customer 1: John Doe
        jdbcTemplate.update("INSERT INTO users (username, password) VALUES (?, ?)",
                "johndoe", passwordEncoder.encode("password123"));
        
        jdbcTemplate.update("INSERT INTO customers (first_name, last_name, phone_number, user_id) VALUES (?, ?, ?, ?)",
                "John", "Doe", "+1-555-0101", 1);

        jdbcTemplate.update("INSERT INTO accounts (type, balance, customer_id) VALUES (?, ?, ?)",
                "SAVINGS", 15430.50, 1);
        
        jdbcTemplate.update("INSERT INTO accounts (type, balance, customer_id) VALUES (?, ?, ?)",
                "CHECKING", 3250.75, 1);

        // Debit Card for Checking Account
        jdbcTemplate.update("INSERT INTO debit_cards (card_number, expiry_date, account_id) VALUES (?, ?, ?)",
                "4532123456789012", LocalDate.of(2027, 12, 31), 2);

        // Credit Card for Checking Account
        jdbcTemplate.update("INSERT INTO credit_cards (card_number, expiry_date, credit_limit, available_credit, account_id) VALUES (?, ?, ?, ?, ?)",
                "5425123456789010", LocalDate.of(2028, 6, 30), 10000.00, 7200.00, 2);

        // Transactions for John's Savings Account
        insertTransaction(1, "DEPOSIT", 5000.00, "Monthly salary deposit", 5);
        insertTransaction(1, "DEPOSIT", 2500.00, "Freelance project payment", 12);
        insertTransaction(1, "WITHDRAWAL", 1500.00, "Transfer to checking", 8);
        insertTransaction(1, "DEPOSIT", 3000.00, "Bonus payment", 15);
        insertTransaction(1, "WITHDRAWAL", 800.00, "Investment transfer", 3);

        // Transactions for John's Checking Account
        insertTransaction(2, "DEPOSIT", 1500.00, "Transfer from savings", 8);
        insertTransaction(2, "WITHDRAWAL", 450.50, "Grocery shopping", 2);
        insertTransaction(2, "PAYMENT", 125.00, "Netflix subscription", 1);
        insertTransaction(2, "WITHDRAWAL", 89.99, "Gas station", 3);
        insertTransaction(2, "PAYMENT", 1200.00, "Rent payment", 10);
        insertTransaction(2, "WITHDRAWAL", 65.75, "Restaurant dinner", 1);
        insertTransaction(2, "PAYMENT", 45.00, "Internet bill", 5);

        // Customer 2: Sarah Johnson
        jdbcTemplate.update("INSERT INTO users (username, password) VALUES (?, ?)",
                "sarahj", passwordEncoder.encode("password123"));
        
        jdbcTemplate.update("INSERT INTO customers (first_name, last_name, phone_number, user_id) VALUES (?, ?, ?, ?)",
                "Sarah", "Johnson", "+1-555-0202", 2);

        jdbcTemplate.update("INSERT INTO accounts (type, balance, customer_id) VALUES (?, ?, ?)",
                "BUSINESS", 45780.25, 2);
        
        jdbcTemplate.update("INSERT INTO accounts (type, balance, customer_id) VALUES (?, ?, ?)",
                "SAVINGS", 28900.00, 2);

        // Debit Card for Business Account
        jdbcTemplate.update("INSERT INTO debit_cards (card_number, expiry_date, account_id) VALUES (?, ?, ?)",
                "4916123456789013", LocalDate.of(2029, 3, 31), 3);

        // Credit Card for Business Account
        jdbcTemplate.update("INSERT INTO credit_cards (card_number, expiry_date, credit_limit, available_credit, account_id) VALUES (?, ?, ?, ?, ?)",
                "5555123456789011", LocalDate.of(2028, 9, 30), 25000.00, 18500.00, 3);

        // Transactions for Sarah's Business Account
        insertTransaction(3, "DEPOSIT", 12500.00, "Client payment - Project Alpha", 20);
        insertTransaction(3, "DEPOSIT", 8750.00, "Client payment - Project Beta", 15);
        insertTransaction(3, "WITHDRAWAL", 3200.00, "Office supplies", 12);
        insertTransaction(3, "PAYMENT", 5600.00, "Contractor payment", 10);
        insertTransaction(3, "WITHDRAWAL", 450.00, "Software subscription", 7);
        insertTransaction(3, "DEPOSIT", 15000.00, "Client payment - Project Gamma", 5);
        insertTransaction(3, "PAYMENT", 2100.00, "Marketing expenses", 3);
        insertTransaction(3, "WITHDRAWAL", 890.00, "Business lunch", 2);

        // Transactions for Sarah's Savings Account
        insertTransaction(4, "DEPOSIT", 10000.00, "Quarterly profit transfer", 25);
        insertTransaction(4, "DEPOSIT", 5000.00, "Investment return", 18);
        insertTransaction(4, "WITHDRAWAL", 2500.00, "Emergency fund withdrawal", 8);

        // Customer 3: Michael Chen
        jdbcTemplate.update("INSERT INTO users (username, password) VALUES (?, ?)",
                "mchen", passwordEncoder.encode("password123"));
        
        jdbcTemplate.update("INSERT INTO customers (first_name, last_name, phone_number, user_id) VALUES (?, ?, ?, ?)",
                "Michael", "Chen", "+1-555-0303", 3);

        jdbcTemplate.update("INSERT INTO accounts (type, balance, customer_id) VALUES (?, ?, ?)",
                "CHECKING", 6789.45, 3);
        
        jdbcTemplate.update("INSERT INTO accounts (type, balance, customer_id) VALUES (?, ?, ?)",
                "SAVINGS", 52340.80, 3);

        // Debit Card for Checking Account
        jdbcTemplate.update("INSERT INTO debit_cards (card_number, expiry_date, account_id) VALUES (?, ?, ?)",
                "4024007134567890", LocalDate.of(2027, 8, 31), 5);

        // Credit Card for Checking Account
        jdbcTemplate.update("INSERT INTO credit_cards (card_number, expiry_date, credit_limit, available_credit, account_id) VALUES (?, ?, ?, ?, ?)",
                "5105105105105100", LocalDate.of(2029, 12, 31), 15000.00, 12450.00, 5);

        // Transactions for Michael's Checking Account
        insertTransaction(5, "DEPOSIT", 4500.00, "Bi-weekly paycheck", 14);
        insertTransaction(5, "PAYMENT", 1850.00, "Mortgage payment", 12);
        insertTransaction(5, "WITHDRAWAL", 320.00, "Grocery shopping", 6);
        insertTransaction(5, "PAYMENT", 150.00, "Electric bill", 5);
        insertTransaction(5, "WITHDRAWAL", 75.50, "Coffee shop", 2);
        insertTransaction(5, "PAYMENT", 89.99, "Gym membership", 4);
        insertTransaction(5, "WITHDRAWAL", 200.00, "ATM withdrawal", 1);

        // Transactions for Michael's Savings Account
        insertTransaction(6, "DEPOSIT", 20000.00, "Annual bonus", 30);
        insertTransaction(6, "DEPOSIT", 1500.00, "Auto-save transfer", 20);
        insertTransaction(6, "DEPOSIT", 1500.00, "Auto-save transfer", 10);
        insertTransaction(6, "WITHDRAWAL", 5000.00, "Home renovation", 15);
        insertTransaction(6, "DEPOSIT", 8000.00, "Stock dividend", 7);

        log.info("Created 3 customers with 7 accounts, 6 cards, and 45+ transactions");
    }

    private void insertTransaction(int accountId, String type, double amount, String description, int daysAgo) {
        jdbcTemplate.update("INSERT INTO transactions (type, amount, transaction_date, description, account_id) VALUES (?, ?, ?, ?, ?)",
                type, amount, LocalDateTime.now().minusDays(daysAgo), description, accountId);
    }
}