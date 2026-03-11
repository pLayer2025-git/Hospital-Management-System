package com.project.HospitalManagmentSystem.dto;

import com.project.HospitalManagmentSystem.entity.type.type.BloodGroupType;
import lombok.Data;


public record BloodGroupStats(BloodGroupType bloodGroupType, Long count) {
}
