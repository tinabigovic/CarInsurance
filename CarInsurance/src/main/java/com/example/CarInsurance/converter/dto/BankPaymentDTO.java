package com.example.CarInsurance.converter.dto;

import lombok.Data;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.experimental.SuperBuilder;

@Data
@SuperBuilder
@NoArgsConstructor
public class BankPaymentDTO {

    private long id;

    private String bankName;

    private String transactionNo;

  //  private PaymentDTO payment;
}
