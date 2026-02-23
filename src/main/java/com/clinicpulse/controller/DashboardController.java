package com.clinicpulse.controller;

import com.clinicpulse.repository.doctorRepository;
import com.clinicpulse.repository.TokenRepository;
import com.clinicpulse.model.TokenStatus;

import org.springframework.web.bind.annotation.*;
import java.time.LocalDate;
import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/dashboard")
@CrossOrigin(origins = "http://localhost:5173")
public class DashboardController {

    private final doctorRepository doctorRepository;
    private final TokenRepository tokenRepository;

    public DashboardController(doctorRepository doctorRepository,
                               TokenRepository tokenRepository) {
        this.doctorRepository = doctorRepository;
        this.tokenRepository = tokenRepository;
    }

    @GetMapping
    public Map<String, Object> getDashboardStats() {

        Map<String, Object> stats = new HashMap<>();

        long doctorCount = doctorRepository.count();

        long activeCount =
                tokenRepository.countByStatusAndTokenDate(
                        TokenStatus.ACTIVE,
                        LocalDate.now()
                );

        long completedCount =
                tokenRepository.countByStatusAndTokenDate(
                        TokenStatus.COMPLETED,
                        LocalDate.now()
                );

        long totalToday =
                tokenRepository.countByTokenDate(LocalDate.now());

        stats.put("doctors", doctorCount);
        stats.put("active", activeCount);
        stats.put("completed", completedCount);
        stats.put("total", totalToday);

        return stats;
    }
}