package com.project.HospitalManagmentSystem.repositories;

import com.project.HospitalManagmentSystem.entity.type.Appointments;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AppointmentsRepository extends JpaRepository<Appointments, Long> {
}