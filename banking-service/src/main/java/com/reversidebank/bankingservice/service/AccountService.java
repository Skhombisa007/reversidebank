package com.reversidebank.bankingservice.service;

import com.reversidebank.bankingservice.dto.AccountResponse;
import com.reversidebank.bankingservice.dto.OpenAccountRequest;
import com.reversidebank.bankingservice.model.Account;
import com.reversidebank.bankingservice.repository.AccountRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.security.SecureRandom;

@Service
@RequiredArgsConstructor
public class AccountService {

    private static final int MAX_NUMBER_ATTEMPTS = 5;

    private final AccountRepository accountRepository;
    private final SecureRandom random = new SecureRandom();

    @Transactional
    public AccountResponse openAccount(OpenAccountRequest request) {
        Account account = Account.builder()
                .accountNumber(generateUniqueAccountNumber())
                .customerId(request.customerId())
                .accountType(request.accountType())
                .build();

        return AccountResponse.from(accountRepository.saveAndFlush(account));
    }

    private String generateUniqueAccountNumber() {
        for (int attempt = 0; attempt < MAX_NUMBER_ATTEMPTS; attempt++) {
            String candidate = String.valueOf(1_000_000_000L + random.nextLong(9_000_000_000L));
            if (!accountRepository.existsByAccountNumber(candidate)) {
                return candidate;
            }
        }
        throw new IllegalStateException("Could not generate a unique account number");
    }
}