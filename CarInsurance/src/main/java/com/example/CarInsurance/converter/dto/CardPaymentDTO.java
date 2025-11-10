package com.example.CarInsurance.converter.dto;

import com.example.CarInsurance.model.payment.CardType;
import lombok.Data;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.experimental.SuperBuilder;

@Data
@SuperBuilder
@NoArgsConstructor
public class CardPaymentDTO {

    private long id;

    private String cardHolder;

    private String cardNumber;

 //   private CardTypeDTO cardType;
    private long cardTypeId;
}
