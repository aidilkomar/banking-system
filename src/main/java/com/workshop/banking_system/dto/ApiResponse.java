package com.workshop.banking_system.dto;

public record ApiResponse<T>(
        boolean success,
        String message,
        T data
) {
}
