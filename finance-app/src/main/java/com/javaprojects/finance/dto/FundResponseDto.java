
package com.javaprojects.finance.dto;

import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDate;

@Data
public class FundResponseDto {

    private Long id;

    private String fundName;

    private BigDecimal initialInvestment;

    private BigDecimal currentBalance;

    private LocalDate createdDate;
}
