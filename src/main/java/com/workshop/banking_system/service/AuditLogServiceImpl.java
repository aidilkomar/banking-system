package com.workshop.banking_system.service;

import com.workshop.banking_system.entity.AuditLog;
import com.workshop.banking_system.repository.AuditLogRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class AuditLogServiceImpl implements AuditLogService{
    private final AuditLogRepository auditLogRepository;

    public void log(String username, String action) {

        AuditLog audit = new AuditLog();

        audit.setUsername(username);
        audit.setAction(action);
        audit.setCreatedAt(LocalDateTime.now());

        auditLogRepository.save(audit);
    }
}
