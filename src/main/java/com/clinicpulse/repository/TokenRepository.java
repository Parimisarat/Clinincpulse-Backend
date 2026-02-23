package com.clinicpulse.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.clinicpulse.model.Token;
import com.clinicpulse.model.TokenStatus;

import java.time.LocalDate;
import java.util.List;

public interface TokenRepository extends JpaRepository<Token, Long> {

    @Query("SELECT MAX(t.tokenNumber) FROM Token t WHERE t.doctor.id = :doctorId AND t.tokenDate = :date")
    Integer findMaxTokenNumber(@Param("doctorId") Long doctorId,
                               @Param("date") LocalDate date);

    List<Token> findByTokenDate(LocalDate tokenDate);

    long countByStatusAndTokenDate(TokenStatus status, LocalDate tokenDate);

    long countByTokenDate(LocalDate tokenDate);
}