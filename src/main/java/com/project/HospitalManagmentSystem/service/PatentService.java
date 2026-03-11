package com.project.HospitalManagmentSystem.service;

import com.project.HospitalManagmentSystem.entity.type.Patient;
import com.project.HospitalManagmentSystem.repositories.PatientRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class PatentService {

    private final PatientRepository patientRepository;
    @Transactional//it will bring entity manager persistent context come into play.
    public void testPatient()
    {
        Patient p1=patientRepository.findById(1L).orElseThrow();
        Patient p2=patientRepository.findById(1L).orElseThrow();
        System.out.println(p1+"  "+p2);
        System.out.println(p1==p2);//it will result false when @transactional is not written
    }
    @Transactional
    public void deletePatientById(Long id)
    {
        Patient patient=patientRepository.findById(id).orElseThrow();
        patientRepository.deleteById(id);
    }
}
