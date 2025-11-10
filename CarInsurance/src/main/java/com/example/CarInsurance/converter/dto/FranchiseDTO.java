package com.example.CarInsurance.converter.dto;

import lombok.Data;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.experimental.SuperBuilder;

@Data
@SuperBuilder
@NoArgsConstructor
public class FranchiseDTO {

    private long id;

    private int percentage;

   // private ProposalDTO proposal;

  //  private InsuranceItemDTO insuranceItem;
}
