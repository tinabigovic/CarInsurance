package com.example.CarInsurance.converter.dto;

import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.SuperBuilder;

import java.util.List;

@Data
@SuperBuilder
@NoArgsConstructor
public class InsurancePlanDTO {

    private long id;

    private String name;

    private boolean isPremium;

    private double totalAmount;

    private String isDeleted;
   // private List<ProposalDTO> proposals;

    private List<InsuranceItemDTO> insuranceItems;
}
