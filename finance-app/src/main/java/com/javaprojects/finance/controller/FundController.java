
package com.javaprojects.finance.controller;

import com.javaprojects.finance.dto.FundRequestDto;
import com.javaprojects.finance.dto.FundResponseDto;
import com.javaprojects.finance.dto.DailyExpenseRequestDto;
import com.javaprojects.finance.dto.FundTransactionResponseDto;
import com.javaprojects.finance.service.FundService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.List;

@RestController
@RequestMapping("/api/funds")
@RequiredArgsConstructor
public class FundController {

    private final FundService fundService;

    // Create initial investment fund
    @PostMapping
    public ResponseEntity<FundResponseDto> createFund(
            @Valid @RequestBody FundRequestDto request) {

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(fundService.createFund(request));
    }

    // Get current fund balance
    @GetMapping("/balance")
    public ResponseEntity<FundResponseDto> getFundBalance() {

        return ResponseEntity.ok(
                fundService.getFundBalance()
        );
    }

    // Add additional investment
    @PostMapping("/investment")
    public ResponseEntity<FundResponseDto> addInvestment(
            @RequestParam BigDecimal amount) {

        return ResponseEntity.ok(
                fundService.addInvestment(amount)
        );
    }

    // Record daily expenses
    @PostMapping("/expenses")
    public ResponseEntity<FundResponseDto> recordDailyExpense(
            @Valid @RequestBody DailyExpenseRequestDto request) {

        return ResponseEntity.ok(
                fundService.recordDailyExpense(request)
        );
    }

    // Get complete fund transaction history
    @GetMapping("/transactions")
    public ResponseEntity<List<FundTransactionResponseDto>> getTransactions() {

        return ResponseEntity.ok(
                fundService.getTransactions()
        );
    }
}
