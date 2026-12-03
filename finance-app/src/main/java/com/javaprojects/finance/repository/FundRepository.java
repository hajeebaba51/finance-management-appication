package com.javaprojects.finance.repository;

import com.javaprojects.finance.entity.Fund;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Lock;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import jakarta.persistence.LockModeType;
import java.util.Optional;

public interface FundRepository extends JpaRepository<Fund, Long> {

    @Lock(LockModeType.PESSIMISTIC_WRITE)
    @Query("SELECT f FROM Fund f WHERE f.id = :id")
    Optional<Fund> findByIdForUpdate(@Param("id") Long id);
}