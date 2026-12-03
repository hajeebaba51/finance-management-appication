package com.javaprojects.finance.service;

import com.javaprojects.finance.dto.FundRequestDto;
import com.javaprojects.finance.dto.FundResponseDto;
import com.javaprojects.finance.dto.DailyExpenseRequestDto;
import com.javaprojects.finance.dto.FundTransactionResponseDto;

import java.math.BigDecimal;
import java.util.List;

public interface FundService {

    // Create initial investment fund
    FundResponseDto createFund(FundRequestDto request);

    // Get current fund balance
    FundResponseDto getFundBalance();

    // Add additional investment
    FundResponseDto addInvestment(BigDecimal amount);

    // Deduct loan amount during account creation
    void deductLoanAmount(Long userId, BigDecimal amount);

    // Add EMI collection during payment creation
    void addEmiCollection(Long userId, BigDecimal amount);

    // Record daily expenses
    FundResponseDto recordDailyExpense(DailyExpenseRequestDto request);

    // Get all fund transactions
    List<FundTransactionResponseDto> getTransactions();
}