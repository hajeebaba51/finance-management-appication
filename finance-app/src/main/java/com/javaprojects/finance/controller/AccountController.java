package com.javaprojects.finance.controller;

import com.javaprojects.finance.dto.AccountRequestDto;
import com.javaprojects.finance.dto.AccountResponseDto;
import com.javaprojects.finance.service.AccountService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/accounts")
@RequiredArgsConstructor
public class AccountController {

    private final AccountService accountService;

    // Create account for a user
    @PostMapping("/{userId}")
    public ResponseEntity<AccountResponseDto> createAccount(
            @PathVariable Long userId,
            @Valid @RequestBody AccountRequestDto request) {

        AccountResponseDto response =
                accountService.createAccount(userId, request);

        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    // Get account by user ID
    @GetMapping("/{userId}")
    public ResponseEntity<AccountResponseDto> getAccountByUserId(
            @PathVariable Long userId) {

        return ResponseEntity.ok(
                accountService.getAccountByUserId(userId)
        );
    }

    // Get all accounts
    @GetMapping
    public ResponseEntity<List<AccountResponseDto>> getAllAccounts() {

        return ResponseEntity.ok(
                accountService.getAllAccounts()
        );
    }

    // Update account
    @PutMapping("/{userId}")
    public ResponseEntity<AccountResponseDto> updateAccount(
            @PathVariable Long userId,
            @Valid @RequestBody AccountRequestDto request) {

        return ResponseEntity.ok(
                accountService.updateAccount(userId, request)
        );
    }

    // Cancel account
    @PatchMapping("/{userId}/cancel")
    public ResponseEntity<Void> cancelAccount(
            @PathVariable Long userId) {

        accountService.cancelAccount(userId);

        return ResponseEntity.noContent().build();
    }
}
