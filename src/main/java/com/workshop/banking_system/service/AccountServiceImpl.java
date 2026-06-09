package com.workshop.banking_system.service;

import com.workshop.banking_system.dto.CreateAccountRequest;
import com.workshop.banking_system.entity.Account;
import com.workshop.banking_system.entity.User;
import com.workshop.banking_system.repository.AccountRepository;
import com.workshop.banking_system.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
@RequiredArgsConstructor
public class AccountServiceImpl implements AccountService {
    private final AccountRepository accountRepository;
    private final UserRepository userRepository;
    private final AuditLogService auditLogService;

    public Account createAccount(String username, CreateAccountRequest request) {

        Optional<User> user = userRepository.findByUsername(username);

        Account account = new Account();
        account.setUser(user.get());
        account.setAccountNumber(generateAccountNumber());
        account.setBalance(request.initialBalance());

        accountRepository.save(account);

        auditLogService.log(
                username,
                "CREATE_ACCOUNT"
        );
        return account;
    }

    private String generateAccountNumber() {
        return "ACC-" + System.currentTimeMillis();
    }
}
