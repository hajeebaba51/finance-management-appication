package com.javaprojects.finance.repository;

import com.javaprojects.finance.entity.FundTransaction;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface FundTransactionRepository
        extends JpaRepository<FundTransaction, Long> {

    List<FundTransaction> findAllByOrderByTransactionDateDesc();
}