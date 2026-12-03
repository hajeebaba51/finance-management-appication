package com.javaprojects.finance.repository;

import com.javaprojects.finance.entity.Account;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface AccountRepository extends JpaRepository<Account, Long> {

    // Find account using the associated user's ID
    Optional<Account> findByUserId(Long userId);

    // Check whether an account already exists for a user
    boolean existsByUserId(Long userId);
}