package com.example.CarInsurance.converter.dto;

import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.SuperBuilder;

@Data
@SuperBuilder
@NoArgsConstructor

public class PaymentDTO {

    private long proposalId;

    private ChequePaymentDTO chequePayment;

    private CardPaymentDTO cardPayment;

    private BankPaymentDTO bankPayment;

    private long paymentModeId;

   // private PolicyDTO policy;
}
