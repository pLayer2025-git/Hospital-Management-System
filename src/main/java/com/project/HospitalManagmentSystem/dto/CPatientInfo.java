package com.project.HospitalManagmentSystem.dto;

import lombok.Data;

/**
 * @param name here final will force @Data to generate required constructors else we need to explicit write allargs and noargs constructor annotations
 */
//@Data
public record CPatientInfo(Long id, String name) {
}
