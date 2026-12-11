package com.reversidebank.bankingservice.dto;

import com.reversidebank.bankingservice.model.AccountType;
import jakarta.validation.constraints.NotNull;

import java.util.UUID;

public record OpenAccountRequest(
        @NotNull(message = "customerId is required") UUID customerId,
        @NotNull(message = "accountType is required") AccountType accountType
) {}