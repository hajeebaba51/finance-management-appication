
package com.javaprojects.finance.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDate;

@Entity
@Table(name = "funds")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Fund {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String fundName;

    @Column(nullable = false, precision = 12, scale = 2)
    private BigDecimal initialInvestment;

    @Column(nullable = false, precision = 12, scale = 2)
    private BigDecimal currentBalance;

    @Column(nullable = false)
    private LocalDate createdDate;

    @Version
    private Long version;
}
