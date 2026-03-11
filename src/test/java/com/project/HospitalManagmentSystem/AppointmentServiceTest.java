package com.project.HospitalManagmentSystem;

import com.project.HospitalManagmentSystem.entity.type.Appointments;
import com.project.HospitalManagmentSystem.service.AppointmentService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.time.LocalDateTime;
@SpringBootTest
public class AppointmentServiceTest {
    @Autowired
    private AppointmentService appointmentService;
    @Test
    public void checkAppointmentService()
    {
        Appointments appointments=Appointments.builder().
                appointmentTime(LocalDateTime.of(2026,2,15,10,10,10)).reason("Sickness").status("pending")
                .build();
        System.out.println(appointmentService.createNewAppointment(2L,2L,appointments));
    }
}
