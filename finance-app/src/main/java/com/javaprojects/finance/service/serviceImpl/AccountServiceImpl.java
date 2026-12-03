package com.javaprojects.finance.service.serviceImpl;

import com.javaprojects.finance.dto.AccountRequestDto;
import com.javaprojects.finance.dto.AccountResponseDto;
import com.javaprojects.finance.entity.Account;
import com.javaprojects.finance.entity.User;
import com.javaprojects.finance.enums.AccountStatus;
import com.javaprojects.finance.repository.AccountRepository;
import com.javaprojects.finance.repository.UserRepository;
import com.javaprojects.finance.service.AccountService;
import com.javaprojects.finance.service.FundService;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

@Service
public class AccountServiceImpl implements AccountService {

    private final UserRepository userRepository;
    private final AccountRepository accountRepository;
    private final FundService fundService;

    public AccountServiceImpl(
            UserRepository userRepository,
            AccountRepository accountRepository,
            FundService fundService) {

        this.userRepository = userRepository;
        this.accountRepository = accountRepository;
        this.fundService = fundService;
    }

    @Override
    @Transactional
    public AccountResponseDto createAccount(
            Long userId,
            AccountRequestDto request) {

        User user = userRepository.findById(userId)
                .orElseThrow(() ->
                        new RuntimeException("User not found"));

        if (accountRepository.existsByUserId(userId)) {
            throw new RuntimeException("Account already exists");
        }

        BigDecimal totalAmount = request.getLoanAmount()
                .add(request.getInterestAmount());

        BigDecimal scheduledAmount = request.getWeeklyEmi()
                .multiply(BigDecimal.valueOf(request.getNoOfWeeks()));

        if (scheduledAmount.compareTo(totalAmount) != 0) {
            throw new IllegalArgumentException(
                    "EMI schedule does not match total payable amount");
        }

        Account account = new Account();

        account.setUser(user);
        account.setLoanAmount(request.getLoanAmount());
        account.setInterestAmount(request.getInterestAmount());
        account.setTotalAmountWithInterest(totalAmount);
        account.setNoOfWeeks(request.getNoOfWeeks());
        account.setWeeklyEmi(request.getWeeklyEmi());
        account.setStartDate(
                request.getStartDate() != null
                        ? request.getStartDate()
                        : LocalDate.now());
        account.setStatus(AccountStatus.ACTIVE);

        Account savedAccount = accountRepository.save(account);

        fundService.deductLoanAmount(
                userId, request.getLoanAmount());

        return mapToResponseDto(savedAccount);
    }

    @Override
    public AccountResponseDto getAccountByUserId(Long userId) {

            Account account = accountRepository.findByUserId(userId)
                    .orElseThrow(() ->
                            new RuntimeException(
                                    "Account not found for user ID: " + userId));

            return mapToResponseDto(account);
        }

    @Override
    public List<AccountResponseDto> getAllAccounts() {
        return accountRepository.findAll()
                .stream()
                .map(this::mapToResponseDto)
                .toList();
    }

    @Override
    @Transactional
    public AccountResponseDto updateAccount(
            Long userId,
            AccountRequestDto request) {

        Account account = accountRepository.findByUserId(userId)
                .orElseThrow(() ->
                        new RuntimeException(
                                "Account not found for user ID: " + userId));

        // Validate account status
        if (account.getStatus() != AccountStatus.ACTIVE) {
            throw new IllegalStateException(
                    "Only active accounts can be updated");
        }

        // Update only before repayments begin
        // (Replace this check with your actual payment/installment check
        // when the Payment module is implemented.)

        BigDecimal totalAmount = request.getLoanAmount()
                .add(request.getInterestAmount());

        BigDecimal scheduledAmount = request.getWeeklyEmi()
                .multiply(BigDecimal.valueOf(request.getNoOfWeeks()));

        if (scheduledAmount.compareTo(totalAmount) != 0) {
            throw new IllegalArgumentException(
                    "Weekly EMI multiplied by number of weeks must equal total amount");
        }

        account.setLoanAmount(request.getLoanAmount());
        account.setInterestAmount(request.getInterestAmount());
        account.setTotalAmountWithInterest(totalAmount);
        account.setNoOfWeeks(request.getNoOfWeeks());
        account.setWeeklyEmi(request.getWeeklyEmi());

        if (request.getStartDate() != null) {
            account.setStartDate(request.getStartDate());
        }

        Account updatedAccount = accountRepository.save(account);

        return mapToResponseDto(updatedAccount);
    }

    @Override
    @Transactional
    public void cancelAccount(Long userId) {

        Account account = accountRepository.findByUserId(userId)
                .orElseThrow(() ->
                        new RuntimeException(
                                "Account not found for user ID: " + userId));

        if (account.getStatus() != AccountStatus.ACTIVE) {
            throw new IllegalStateException(
                    "Only active accounts can be cancelled");
        }

        account.setStatus(AccountStatus.CANCELLED);

        accountRepository.save(account);
    }

    private AccountResponseDto mapToResponseDto(Account account) {

        AccountResponseDto response = new AccountResponseDto();

        response.setUserId(account.getUser().getId());
        response.setName(account.getUser().getName());
        response.setPhoneNumber(account.getUser().getPhoneNumber());
        response.setCity(account.getUser().getCity());

        response.setLoanAmount(account.getLoanAmount());
        response.setInterestAmount(account.getInterestAmount());
        response.setTotalAmountWithInterest(
                account.getTotalAmountWithInterest());
        response.setNoOfWeeks(account.getNoOfWeeks());
        response.setWeeklyEmi(account.getWeeklyEmi());
        response.setStartDate(account.getStartDate());
        response.setStatus(account.getStatus());

        return response;
    }


}
