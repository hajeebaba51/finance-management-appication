package com.javaprojects.finance.service.serviceImpl;

import com.javaprojects.finance.dto.*;
import com.javaprojects.finance.entity.Fund;
import com.javaprojects.finance.entity.FundTransaction;
import com.javaprojects.finance.enums.FundTransactionType;
import com.javaprojects.finance.repository.FundRepository;
import com.javaprojects.finance.repository.FundTransactionRepository;
import com.javaprojects.finance.service.FundService;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@Service
public class FundServiceImpl implements FundService {

    private final FundRepository fundRepository;
    private final FundTransactionRepository transactionRepository;

    public FundServiceImpl(
            FundRepository fundRepository,
            FundTransactionRepository transactionRepository) {

        this.fundRepository = fundRepository;
        this.transactionRepository = transactionRepository;
    }

    // 1. Create initial investment fund
    @Override
    @Transactional
    public FundResponseDto createFund(FundRequestDto request) {

        if (fundRepository.count() > 0) {
            throw new IllegalStateException(
                    "Investment fund already exists");
        }

        validateAmount(request.getInitialInvestment());

        Fund fund = new Fund();

        fund.setFundName(
                request.getFundName() != null
                        ? request.getFundName()
                        : "Main Investment Fund");

        fund.setInitialInvestment(request.getInitialInvestment());
        fund.setCurrentBalance(request.getInitialInvestment());
        fund.setCreatedDate(LocalDate.now());

        Fund savedFund = fundRepository.save(fund);

        saveTransaction(
                savedFund,
                FundTransactionType.INITIAL_INVESTMENT,
                request.getInitialInvestment(),
                savedFund.getCurrentBalance(),
                "Initial investment"
        );

        return mapToFundResponse(savedFund);
    }

    // 2. Get current fund balance
    @Override
    @Transactional(readOnly = true)
    public FundResponseDto getFundBalance() {

        Fund fund = getFund();

        return mapToFundResponse(fund);
    }

    // 3. Add additional investment
    @Override
    @Transactional
    public FundResponseDto addInvestment(BigDecimal amount) {

        validateAmount(amount);

        Fund fund = getFundForUpdate();

        fund.setCurrentBalance(
                fund.getCurrentBalance().add(amount));

        Fund savedFund = fundRepository.save(fund);

        saveTransaction(
                savedFund,
                FundTransactionType.ADDITIONAL_INVESTMENT,
                amount,
                savedFund.getCurrentBalance(),
                "Additional investment"
        );

        return mapToFundResponse(savedFund);
    }

    // 4. Deduct loan amount during account creation
    @Override
    @Transactional
    public void deductLoanAmount(Long userId, BigDecimal amount) {

        validateAmount(amount);

        Fund fund = getFundForUpdate();

        if (fund.getCurrentBalance().compareTo(amount) < 0) {
            throw new IllegalStateException(
                    "Insufficient fund balance to disburse loan");
        }

        fund.setCurrentBalance(
                fund.getCurrentBalance().subtract(amount));

        Fund savedFund = fundRepository.save(fund);

        saveTransaction(
                savedFund,
                FundTransactionType.LOAN_DISBURSEMENT,
                amount,
                savedFund.getCurrentBalance(),
                "Loan disbursed to user ID: " + userId
        );
    }

    // 5. Add EMI collection during payment creation
    @Override
    @Transactional
    public void addEmiCollection(Long userId, BigDecimal amount) {

        validateAmount(amount);

        Fund fund = getFundForUpdate();

        fund.setCurrentBalance(
                fund.getCurrentBalance().add(amount));

        Fund savedFund = fundRepository.save(fund);

        saveTransaction(
                savedFund,
                FundTransactionType.EMI_COLLECTION,
                amount,
                savedFund.getCurrentBalance(),
                "EMI collected from user ID: " + userId
        );
    }

    // 6. Record daily expenses
    @Override
    @Transactional
    public FundResponseDto recordDailyExpense(
            DailyExpenseRequestDto request) {

        validateAmount(request.getAmount());

        Fund fund = getFundForUpdate();

        if (fund.getCurrentBalance().compareTo(
                request.getAmount()) < 0) {

            throw new IllegalStateException(
                    "Insufficient fund balance");
        }

        fund.setCurrentBalance(
                fund.getCurrentBalance().subtract(
                        request.getAmount()));

        Fund savedFund = fundRepository.save(fund);

        saveTransaction(
                savedFund,
                FundTransactionType.DAILY_EXPENSE,
                request.getAmount(),
                savedFund.getCurrentBalance(),
                request.getDescription()
        );

        return mapToFundResponse(savedFund);
    }

    // 7. Get all fund transactions
    @Override
    @Transactional(readOnly = true)
    public List<FundTransactionResponseDto> getTransactions() {

        return transactionRepository
                .findAllByOrderByTransactionDateDesc()
                .stream()
                .map(this::mapToTransactionResponse)
                .toList();
    }

    // Helper method: Get fund
    private Fund getFund() {

        return fundRepository.findById(1L)
                .orElseThrow(() ->
                        new IllegalStateException(
                                "Investment fund not found"));
    }

    // Helper method: Get fund with database write lock
    private Fund getFundForUpdate() {

        return fundRepository.findByIdForUpdate(1L)
                .orElseThrow(() ->
                        new IllegalStateException(
                                "Investment fund not found"));
    }

    // Helper method: Validate amount
    private void validateAmount(BigDecimal amount) {

        if (amount == null ||
                amount.compareTo(BigDecimal.ZERO) <= 0) {

            throw new IllegalArgumentException(
                    "Amount must be greater than zero");
        }
    }

    // Helper method: Save fund transaction
    private void saveTransaction(
            Fund fund,
            FundTransactionType type,
            BigDecimal amount,
            BigDecimal balanceAfter,
            String description) {

        FundTransaction transaction = new FundTransaction();

        transaction.setFund(fund);
        transaction.setTransactionType(type);
        transaction.setAmount(amount);
        transaction.setBalanceAfter(balanceAfter);
        transaction.setDescription(description);
        transaction.setTransactionDate(LocalDateTime.now());

        transactionRepository.save(transaction);
    }

    // Helper method: Convert Fund entity to response DTO
    private FundResponseDto mapToFundResponse(Fund fund) {

        FundResponseDto response = new FundResponseDto();

        response.setId(fund.getId());
        response.setFundName(fund.getFundName());
        response.setInitialInvestment(fund.getInitialInvestment());
        response.setCurrentBalance(fund.getCurrentBalance());
        response.setCreatedDate(fund.getCreatedDate());

        return response;
    }

    // Helper method: Convert transaction entity to response DTO
    private FundTransactionResponseDto mapToTransactionResponse(
            FundTransaction transaction) {

        FundTransactionResponseDto response =
                new FundTransactionResponseDto();

        response.setId(transaction.getId());
        response.setTransactionType(
                transaction.getTransactionType());
        response.setAmount(transaction.getAmount());
        response.setBalanceAfter(transaction.getBalanceAfter());
        response.setDescription(transaction.getDescription());
        response.setTransactionDate(
                transaction.getTransactionDate());

        return response;
    }
}