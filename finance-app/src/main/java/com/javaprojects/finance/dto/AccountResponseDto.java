package com.javaprojects.finance.dto;

import java.math.BigDecimal;
import java.time.LocalDate;

import com.javaprojects.finance.enums.AccountStatus;
import lombok.*;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class AccountResponseDto {

    private Long userId;
    private String name;
    private String phoneNumber;
    private String city;

    private BigDecimal loanAmount;
    private BigDecimal interestAmount;
    private BigDecimal totalAmountWithInterest;
    private Integer noOfWeeks;
    private BigDecimal weeklyEmi;
    private LocalDate startDate;
    private AccountStatus status;;
}
