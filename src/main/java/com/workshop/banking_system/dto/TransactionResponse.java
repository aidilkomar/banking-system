package com.workshop.banking_system.dto;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public record TransactionResponse(
        Long transactionId,
        String fromAccount,
        String toAccount,
        BigDecimal amount,
        LocalDateTime transactionDate
) {}
