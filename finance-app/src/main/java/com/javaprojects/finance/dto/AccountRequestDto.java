
package com.javaprojects.finance.dto;

import java.math.BigDecimal;
import java.time.LocalDate;

import jakarta.validation.constraints.*;

import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class AccountRequestDto {

    @NotNull(message = "Loan amount is required")
    @DecimalMin(value = "0.01",
            message = "Loan amount must be greater than zero")
    private BigDecimal loanAmount;

    @NotNull(message = "Interest amount is required")
    @DecimalMin(value = "0.00",
            message = "Interest cannot be negative")
    private BigDecimal interestAmount;

    @NotNull(message = "Number of weeks is required")
    @Positive(message = "Number of weeks must be greater than zero")
    private Integer noOfWeeks;

    @NotNull(message = "Weekly EMI is required")
    @DecimalMin(value = "0.01",
            message = "Weekly EMI must be greater than zero")
    private BigDecimal weeklyEmi;

    private LocalDate startDate;
}
