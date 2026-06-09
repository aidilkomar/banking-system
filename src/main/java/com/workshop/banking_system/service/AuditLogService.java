package com.workshop.banking_system.service;

public interface AuditLogService {
    void log(String username, String login);
}
