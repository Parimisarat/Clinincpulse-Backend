package com.clinicpulse.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

import com.clinicpulse.model.Token;
import com.clinicpulse.model.TokenStatus;
import com.clinicpulse.model.Doctor;
import com.clinicpulse.repository.TokenRepository;
import com.clinicpulse.repository.doctorRepository;

@Service
public class TokenService {

    @Autowired
    private TokenRepository tokenRepository;

    @Autowired
    private doctorRepository doctorRepository;

    public Token generateToken(Long doctorId, String patientName, String patientPhone) {

        Doctor doctor = doctorRepository.findById(doctorId)
                .orElseThrow(() -> new RuntimeException("Doctor not found"));

        LocalDate today = LocalDate.now();

        Integer maxToken = tokenRepository.findMaxTokenNumber(doctorId, today);
        int nextTokenNumber = (maxToken == null) ? 1 : maxToken + 1;

        Token token = new Token();
        token.setDoctor(doctor);
        token.setPatientName(patientName);
        token.setPatientPhone(patientPhone);
        token.setTokenNumber(nextTokenNumber);
        token.setTokenDate(today);
        token.setStatus(TokenStatus.ACTIVE);

        return tokenRepository.save(token);
    }

    public Token markCompleted(Long tokenId) {

        Token token = tokenRepository.findById(tokenId)
                .orElseThrow(() -> new RuntimeException("Token not found"));

        token.setStatus(TokenStatus.COMPLETED);

        return tokenRepository.save(token);
    }
}