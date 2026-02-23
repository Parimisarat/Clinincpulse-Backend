package com.clinicpulse.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.clinicpulse.model.Doctor;

public interface doctorRepository extends JpaRepository<Doctor, Long> {
}