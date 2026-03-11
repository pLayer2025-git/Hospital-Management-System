package com.project.HospitalManagmentSystem.service;

import com.project.HospitalManagmentSystem.entity.type.Insurance;
import com.project.HospitalManagmentSystem.entity.type.Patient;
import com.project.HospitalManagmentSystem.repositories.InsuranceRepository;
import com.project.HospitalManagmentSystem.repositories.PatientRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class InsuranceService {
    public final InsuranceRepository insuranceRepository;
    private final PatientRepository patientRepository;
    @Transactional
    public Insurance assignInsuranceToPatient(Insurance insurance,Long id)
    {
      Patient patient=patientRepository.findById(id).orElseThrow();
      insurance.setPatient(patient);//optional
      //below , patient is in persist state and insurance in transactional, which is not allowed
        //so insurance must also be in persist state so we will use Cascade.persist
      patient.setInsurance(insurance);//now patient is dirtied, need to be updated
        return insurance;
    }
}
