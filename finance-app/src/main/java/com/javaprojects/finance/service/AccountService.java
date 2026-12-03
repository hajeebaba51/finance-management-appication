package com.javaprojects.finance.service;

import com.javaprojects.finance.dto.AccountRequestDto;
import com.javaprojects.finance.dto.AccountResponseDto;
import com.javaprojects.finance.entity.Account;
import java.util.List;
import org.springframework.stereotype.Service;

@Service
public interface AccountService {

    public AccountResponseDto createAccount(Long userId, AccountRequestDto request);

    // Get account details using user ID
    AccountResponseDto getAccountByUserId(Long userId);

    // Get all accounts
    List<AccountResponseDto> getAllAccounts();

    // Update account details
    AccountResponseDto updateAccount(
            Long userId,
            AccountRequestDto request);

    // Cancel an account
    void cancelAccount(Long userId);
}