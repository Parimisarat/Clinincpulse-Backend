package com.clinicpulse.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import com.clinicpulse.model.Doctor;
import com.clinicpulse.repository.doctorRepository;

@Service
public class DoctorService {

    @Autowired
    private doctorRepository doctorRepository;

    public Doctor addDoctor(Doctor doctor) {
        return doctorRepository.save(doctor);
    }

    public List<Doctor> getAllDoctors() {
        return doctorRepository.findAll();
    }
}