package com.example.CarInsurance.converter.dto;


import com.example.CarInsurance.model.payment.Payment;
import com.example.CarInsurance.model.proposal.Proposal;
import lombok.Data;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.experimental.SuperBuilder;

import java.time.LocalDateTime;

@Data
@SuperBuilder
@NoArgsConstructor
public class PolicyDTO {

    private long id;

    private LocalDateTime dateSigned;

    private LocalDateTime moneyReceivedDate;

    private double amount;

    //   private boolean isDeleted = false;

   // private ProposalDTO proposal;
}
