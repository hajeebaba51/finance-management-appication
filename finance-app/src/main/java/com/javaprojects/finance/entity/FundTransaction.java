package com.javaprojects.finance.entity;
import com.javaprojects.finance.enums.FundTransactionType;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDateTime;

    @Entity
    @Table(name = "fund_transactions")
    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    public class FundTransaction {

        @Id
        @GeneratedValue(strategy = GenerationType.IDENTITY)
        private Long id;

        @ManyToOne(fetch = FetchType.LAZY)
        @JoinColumn(name = "fund_id", nullable = false)
        private Fund fund;

        @Enumerated(EnumType.STRING)
        @Column(nullable = false)
        private FundTransactionType transactionType;

        @Column(nullable = false, precision = 12, scale = 2)
        private BigDecimal amount;

        @Column(nullable = false, precision = 12, scale = 2)
        private BigDecimal balanceAfter;

        private String description;

        @Column(nullable = false)
        private LocalDateTime transactionDate;
    }


