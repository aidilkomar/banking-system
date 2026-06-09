package com.workshop.banking_system.dto;

public record LoginRequest(
        String username,
        String password
) {
}
