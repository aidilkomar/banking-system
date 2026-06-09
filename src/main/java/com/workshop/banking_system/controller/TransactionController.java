package com.workshop.banking_system.controller;

import com.workshop.banking_system.dto.ApiResponse;
import com.workshop.banking_system.dto.TransactionResponse;
import com.workshop.banking_system.dto.TransferRequest;
import com.workshop.banking_system.entity.Transaction;
import com.workshop.banking_system.service.TransactionService;
import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/transactions")
@RequiredArgsConstructor
public class TransactionController {

    private final TransactionService transactionService;

    @GetMapping("/history/{accountId}")
    public ResponseEntity<Page<TransactionResponse>> history(
            @PathVariable Long accountId,
            Pageable pageable
    ) {

        return ResponseEntity.ok(
                transactionService.history(
                        accountId,
                        pageable
                )
        );
    }

    @PostMapping("/transfer")
    public ResponseEntity<ApiResponse<Void>> transfer(@RequestBody TransferRequest request, HttpServletRequest http) {
        var username = (String) http.getAttribute("username");
        transactionService.transfer(username, request);
        return ResponseEntity.ok(new ApiResponse<>(
                true,
                "Transfer successful",
                null
        ));
    }
}
