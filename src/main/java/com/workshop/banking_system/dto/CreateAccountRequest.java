package com.workshop.banking_system.dto;

import java.math.BigDecimal;

public record CreateAccountRequest(
        BigDecimal initialBalance
) {
}
