package com.clinicpulse.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;
import java.util.Map;

import com.clinicpulse.model.Token;
import com.clinicpulse.service.TokenService;
import com.clinicpulse.repository.TokenRepository;

@RestController
@RequestMapping("/api/tokens")
@CrossOrigin(origins = "http://localhost:5173")
public class TokenController {

    @Autowired
    private TokenService tokenService;

    @Autowired
    private TokenRepository tokenRepository;

    // ✅ Generate Token
    @PostMapping
    public Token generateToken(@RequestBody Map<String, String> request) {

        Long doctorId = Long.parseLong(request.get("doctorId"));
        String patientName = request.get("patientName");
        String patientPhone = request.get("patientPhone");

        return tokenService.generateToken(doctorId, patientName, patientPhone);
    }

    // ✅ Get Today's Tokens
    @GetMapping("/today")
    public List<Token> getTodayTokens() {
        return tokenRepository.findByTokenDate(LocalDate.now());
    }

    // ✅ Mark Token Completed
    @PutMapping("/{tokenId}/complete")
    public Token markCompleted(@PathVariable Long tokenId) {
        return tokenService.markCompleted(tokenId);
    }
}