package com.project.HospitalManagmentSystem;

import com.project.HospitalManagmentSystem.entity.type.Insurance;
import com.project.HospitalManagmentSystem.service.InsuranceService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.time.LocalDate;

@SpringBootTest
public class InsuranceServiceTest {
    @Autowired
    private InsuranceService insuranceService;
    @Test
    public void insuranceTest()
    {
        Insurance insurance=Insurance.builder().provider("Policy Bazar")
                .policyNumber("Bazar123").validUntil(LocalDate.of(2030,1,1)).build();
        System.out.println(insuranceService.assignInsuranceToPatient(insurance,1L));
    }
}
