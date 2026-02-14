package com.project.HospitalManagmentSystem.dto;

import lombok.Data;

@Data
public class CPatientInfo {
    private final Long id;
    private final String name;//here final will force @Data to generate required constructors else we need to explicit write allargs and noargs constructor annotations
}
