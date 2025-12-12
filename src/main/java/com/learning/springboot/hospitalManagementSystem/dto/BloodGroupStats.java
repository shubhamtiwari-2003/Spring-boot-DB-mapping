package com.learning.springboot.hospitalManagementSystem.dto;


import com.learning.springboot.hospitalManagementSystem.entity.type.BloodGroupType;
import lombok.Data;

@Data
public class BloodGroupStats {
    private final BloodGroupType bloodGroupType;
    private final Long count;
}
