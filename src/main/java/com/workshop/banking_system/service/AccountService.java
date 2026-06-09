package com.workshop.banking_system.service;

import com.workshop.banking_system.dto.CreateAccountRequest;
import com.workshop.banking_system.entity.Account;
import com.workshop.banking_system.entity.User;

public interface AccountService {
    Account createAccount(String user, CreateAccountRequest request);
}
