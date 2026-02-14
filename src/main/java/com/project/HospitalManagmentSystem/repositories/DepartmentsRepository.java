package com.project.HospitalManagmentSystem.repositories;

import com.project.HospitalManagmentSystem.entity.type.Departments;
import org.springframework.data.jpa.repository.JpaRepository;

public interface DepartmentsRepository extends JpaRepository<Departments, Long> {
}