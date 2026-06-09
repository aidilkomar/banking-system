package com.workshop.banking_system.service;

import com.workshop.banking_system.dto.TransactionResponse;
import com.workshop.banking_system.dto.TransferRequest;
import com.workshop.banking_system.entity.Transaction;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface TransactionService {
    void transfer(String username, TransferRequest request);

    Page<TransactionResponse> history(Long accountId, Pageable pageable);
}
