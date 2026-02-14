package com.project.HospitalManagmentSystem.dto;

import com.project.HospitalManagmentSystem.entity.type.type.BloodGroupType;
import lombok.Data;

@Data
public class BloodGroupStats {
    private final BloodGroupType bloodGroupType;
    private final Long count;
}
