package com.project.HospitalManagmentSystem;

import com.project.HospitalManagmentSystem.dto.BloodGroupStats;
import com.project.HospitalManagmentSystem.dto.CPatientInfo;
import com.project.HospitalManagmentSystem.dto.IPatientInfo;
import com.project.HospitalManagmentSystem.entity.type.Patient;
import com.project.HospitalManagmentSystem.repositories.PatientRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.List;

@SpringBootTest
public class PatientServiceTest {
    @Autowired
    private PatientRepository patientRepository;


    @Test
    void getPatientInfo()
    {
//        List<IPatientInfo> patientList=patientRepository.getAllPAtientInfo();
//        for (IPatientInfo p:patientList)
//        {
//            System.out.println(p);
//        }
//        List<Patient> patientList=patientRepository.findAll();
//        for (Patient p:patientList)
//        {
//            System.out.println(p);
//        }

//        List<CPatientInfo> patientList=patientRepository.getAllPatientInfoConcrete();
//        for (CPatientInfo p:patientList)
//        {
//            System.out.println(p);
//        }
//        List<BloodGroupStats> patientList=patientRepository.getBloodCount();
//        for (BloodGroupStats p:patientList)
//        {
//            System.out.println(p);
//        }
          int numOfRowAffected=patientRepository.updateRows("Modi",1L);
        System.out.println(numOfRowAffected);
        System.out.println(patientRepository.findById(1L));
    }


}
