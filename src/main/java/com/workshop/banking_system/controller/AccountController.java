package com.workshop.banking_system.controller;

import com.workshop.banking_system.dto.CreateAccountRequest;
import com.workshop.banking_system.entity.Account;
import com.workshop.banking_system.service.AccountService;
import com.workshop.banking_system.service.UserService;
import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/accounts")
@RequiredArgsConstructor
public class AccountController {

    private final UserService userService;
    private final AccountService accountService;

    @PostMapping
    public ResponseEntity<Account> createAccount(@RequestBody CreateAccountRequest request,
                                                 HttpServletRequest http) {
        String username = (String) http.getAttribute("username");

        var account = accountService.createAccount(username, request);

        return ResponseEntity.ok(account);
    }
}
