package com.example.CarInsurance.converter.dto;

import lombok.Data;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.experimental.SuperBuilder;

import java.util.List;

@Data
@SuperBuilder
@NoArgsConstructor
public class InsuranceItemDTO {

    private long id;

    private String name;

    private boolean isOptional;

    private int franchisePercentage;

    private double amount;

//    private List<FranchiseDTO> franchise;

//    private List<InsurancePlanDTO> insurancePlans;
}
