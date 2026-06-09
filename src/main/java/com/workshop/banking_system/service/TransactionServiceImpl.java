package com.workshop.banking_system.service;

import com.workshop.banking_system.dto.TransactionResponse;
import com.workshop.banking_system.dto.TransferRequest;
import com.workshop.banking_system.entity.Account;
import com.workshop.banking_system.entity.Transaction;
import com.workshop.banking_system.exception.InsufficientBalanceException;
import com.workshop.banking_system.repository.AccountRepository;
import com.workshop.banking_system.repository.TransactionRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class TransactionServiceImpl implements TransactionService {
    private final AccountRepository accountRepository;
    private final TransactionRepository transactionRepository;
    private final AuditLogService auditLogService;

    public Page<TransactionResponse> history(Long accountId, Pageable pageable) {
        var page = transactionRepository.findByFromAccountIdOrToAccountId(
                accountId,
                accountId,
                pageable
        );

        return page.map(tx ->
                new TransactionResponse(
                        tx.getId(),
                        tx.getFromAccount().getAccountNumber(),
                        tx.getToAccount().getAccountNumber(),
                        tx.getAmount(),
                        tx.getTransactionDate()
                )
        );
    }

    @Transactional
    public void transfer(String username, TransferRequest request) {
        Account from = accountRepository.findById(request.fromAccountId())
                .orElseThrow(() -> new RuntimeException("From account not found"));

        Account to = accountRepository.findById(request.toAccountId())
                .orElseThrow(() -> new RuntimeException("To account not found"));

        if (from.getBalance().compareTo(request.amount()) < 0) {
            throw new InsufficientBalanceException(
                    "Insufficient balance"
            );
        }

        //debit
        from.setBalance(from.getBalance().subtract(request.amount()));

        //credit
        to.setBalance(to.getBalance().add(request.amount()));

        accountRepository.save(from);
        accountRepository.save(to);

        Transaction tx = new Transaction();
        tx.setFromAccount(from);
        tx.setToAccount(to);
        tx.setAmount(request.amount());
        tx.setTransactionDate(LocalDateTime.now());

        transactionRepository.save(tx);

        auditLogService.log(
                username,
                "TRANSFER " +
                        request.amount() +
                        " TO " +
                        to.getAccountNumber()
        );
    }
}
