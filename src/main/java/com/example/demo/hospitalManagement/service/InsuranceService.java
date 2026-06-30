package com.example.demo.hospitalManagement.service;

import com.example.demo.hospitalManagement.entity.Insurance;
import com.example.demo.hospitalManagement.entity.Patient;
import com.example.demo.hospitalManagement.repository.InsuranceRepository;
import com.example.demo.hospitalManagement.repository.PatientRepository;
import jakarta.persistence.EntityNotFoundException;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor

public class InsuranceService {
    private final InsuranceRepository insuranceRepository;
    private final  PatientRepository patientRepository;

    @Transactional
    public Patient assignInsurnaceToPatient(Insurance insurance,Long patientId){
        Patient patient=patientRepository.findById(patientId).orElseThrow(() -> new EntityNotFoundException("Patient not found"+ patientId));

        patient.setInsurance(insurance);
        insurance.setPatient(patient); // bidirectional consistency maintainence

        return patient;
    }

    @Transactional
    public Patient disassociateInsurnaceFromPatient(Long patientId){
        Patient patient = patientRepository.findById(patientId)
                .orElseThrow(() -> new EntityNotFoundException("Patient not found with id: " + patientId));

        patient.setInsurance(null);
        return patient;
    }
}
