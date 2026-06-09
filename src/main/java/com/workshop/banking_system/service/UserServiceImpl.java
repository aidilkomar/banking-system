package com.workshop.banking_system.service;

import com.workshop.banking_system.dto.LoginRequest;
import com.workshop.banking_system.dto.LoginResponse;
import com.workshop.banking_system.dto.RegisterRequest;
import com.workshop.banking_system.entity.User;
import com.workshop.banking_system.repository.UserRepository;
import com.workshop.banking_system.util.JwtUtil;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService{
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtUtil jwtUtil;
    private final AuditLogService auditLogService;

    private static final String invalidUsernameOrPasswordMessage = "Invalid username or password!";

    public LoginResponse login(LoginRequest request) {

        var user = userRepository.findByUsername(request.username())
                .orElseThrow(() -> new RuntimeException(invalidUsernameOrPasswordMessage));

        if (!passwordEncoder.matches(request.password(), user.getPassword())) {
            throw new RuntimeException(invalidUsernameOrPasswordMessage);
        }

        String token = jwtUtil.generateToken(user.getUsername());
        auditLogService.log(
                user.getUsername(),
                "LOGIN"
        );

        return new LoginResponse(token);
    }

    public void register(RegisterRequest request) {
        User user = new User();
        user.setUsername(request.username());
        user.setEmail(request.email());
        user.setPassword(passwordEncoder.encode(request.password()));

        userRepository.save(user);
    }
}
