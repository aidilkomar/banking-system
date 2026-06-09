package com.workshop.banking_system.service;

import com.workshop.banking_system.dto.LoginRequest;
import com.workshop.banking_system.dto.LoginResponse;
import com.workshop.banking_system.dto.RegisterRequest;

public interface UserService {
    void register(RegisterRequest request);
    LoginResponse login(LoginRequest request);
}
