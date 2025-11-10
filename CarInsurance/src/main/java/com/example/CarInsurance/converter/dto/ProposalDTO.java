package com.example.CarInsurance.converter.dto;

import com.example.CarInsurance.model.proposal.ProposalStatus;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.SuperBuilder;

import java.util.List;

@Data
@SuperBuilder
@NoArgsConstructor
public class ProposalDTO {

    private long id;

    private String isValid;

    private String creationDate;

    private double amount;

    private String licenceNum;

    private ProposalStatus proposalStatus;

    private PolicyDTO policy;

    private InsurancePlanDTO insurancePlan;

    private List<FranchiseDTO> franchises;

    private CarDTO car;

    private List<DriverDTO> drivers;

    private SubscriberDTO subscriber;


}
