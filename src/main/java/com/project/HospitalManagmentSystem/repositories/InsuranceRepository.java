package com.project.HospitalManagmentSystem.repositories;

import com.project.HospitalManagmentSystem.entity.type.Insurance;
import org.springframework.data.jpa.repository.JpaRepository;

public interface InsuranceRepository extends JpaRepository<Insurance, Long> {
}