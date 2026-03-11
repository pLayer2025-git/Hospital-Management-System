package com.project.HospitalManagmentSystem;

import com.project.HospitalManagmentSystem.service.PatentService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
public class PatientServiceTest {
    @Autowired
    private PatentService patentService;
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
//          int numOfRowAffected=patientRepository.updateRows("Modi",1L);
//        System.out.println(numOfRowAffected);
//        System.out.println(patientRepository.findById(1L));

             patentService.testPatient();
//        patentService.deletePatientById(1L);

    }


}
