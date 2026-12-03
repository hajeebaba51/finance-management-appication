package com.javaprojects.finance.dto;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Data;

import java.math.BigDecimal;

@Data
public class FundRequestDto {

    @Size(max = 100, message = "Fund name cannot exceed 100 characters")
    private String fundName;

    @NotNull(message = "Initial investment is required")
    @DecimalMin(value = "0.01", message = "Initial investment must be greater than zero")
    private BigDecimal initialInvestment;
}
