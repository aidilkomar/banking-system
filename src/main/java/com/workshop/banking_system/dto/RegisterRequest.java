package com.workshop.banking_system.dto;

public record RegisterRequest(
        String username,
        String email,
        String password
) {
}
