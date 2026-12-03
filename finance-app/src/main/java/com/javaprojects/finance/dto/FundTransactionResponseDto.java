
package com.javaprojects.finance.dto;

import com.javaprojects.finance.enums.FundTransactionType;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
public class FundTransactionResponseDto {

    private Long id;

    private FundTransactionType transactionType;

    private BigDecimal amount;

    private BigDecimal balanceAfter;

    private String description;

    private LocalDateTime transactionDate;
}
