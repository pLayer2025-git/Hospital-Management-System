package com.project.HospitalManagmentSystem.repositories;

import com.project.HospitalManagmentSystem.entity.type.Doctor;
import org.springframework.data.jpa.repository.JpaRepository;

public interface DoctorRepository extends JpaRepository<Doctor, Long> {
}