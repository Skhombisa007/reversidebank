package com.reversidebank.bankingservice.dto;

import com.reversidebank.bankingservice.model.Account;
import com.reversidebank.bankingservice.model.AccountStatus;
import com.reversidebank.bankingservice.model.AccountType;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.UUID;

public record AccountResponse(
        UUID id,
        String accountNumber,
        UUID customerId,
        AccountType accountType,
        BigDecimal balance,
        String currency,
        AccountStatus status,
        Instant createdAt
) {
    public static AccountResponse from(Account a) {
        return new AccountResponse(a.getId(), a.getAccountNumber(), a.getCustomerId(),
                a.getAccountType(), a.getBalance(), a.getCurrency(), a.getStatus(), a.getCreatedAt());
    }
}