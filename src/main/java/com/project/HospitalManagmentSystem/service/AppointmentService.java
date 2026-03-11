package com.project.HospitalManagmentSystem.service;

import com.project.HospitalManagmentSystem.entity.type.Appointments;
import com.project.HospitalManagmentSystem.entity.type.Doctor;
import com.project.HospitalManagmentSystem.entity.type.Patient;
import com.project.HospitalManagmentSystem.repositories.AppointmentsRepository;
import com.project.HospitalManagmentSystem.repositories.DoctorRepository;
import com.project.HospitalManagmentSystem.repositories.PatientRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AppointmentService {
private final PatientRepository patientRepository;
private final DoctorRepository doctorRepository;
private final AppointmentsRepository appointmentsRepository;
    @Transactional
    public Appointments createNewAppointment(Long patient_id, Long doctor_id, Appointments appointments)
    {
        Patient patient=patientRepository.findById(patient_id).orElseThrow();
        Doctor doctor=doctorRepository.findById(doctor_id).orElseThrow();
        appointments.setPatient(patient);
        appointments.setDoctor(doctor);
        //till here appointment is in transient state, top make and return it in persist state belw
        appointmentsRepository.save(appointments);
        return appointments;


    }

}
