package com.example.CarInsurance.mapper.payment;

import com.example.CarInsurance.converter.dto.CardPaymentDTO;
import com.example.CarInsurance.mapper.BaseMapper;
import com.example.CarInsurance.model.payment.CardPayment;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class CardPaymentMapper implements BaseMapper<CardPayment, CardPaymentDTO> {

    @Autowired
    CardTypeMapper cardTypeMapper;

    @Override
    public CardPayment dtoToEntity(CardPaymentDTO cardPaymentDTO) {
        if(cardPaymentDTO == null){
            return null;
        }
        CardPayment cardPayment = new CardPayment();
        cardPayment.setId(cardPaymentDTO.getId());
        cardPayment.setCardHolder(cardPaymentDTO.getCardHolder());
        cardPayment.setCardNumber(cardPaymentDTO.getCardNumber());
        //cardPayment.setCardType(cardTypeMapper.dtoToEntity(cardPaymentDTO.getCardType()));
        return cardPayment;
    }

    @Override
    public CardPaymentDTO entityToDto(CardPayment cardPayment) {
        if (cardPayment == null){
            return null;
        }
        CardPaymentDTO cardPaymentDTO = new CardPaymentDTO();
        cardPaymentDTO.setId(cardPayment.getId());
        cardPaymentDTO.setCardHolder(cardPayment.getCardHolder());
        cardPaymentDTO.setCardNumber(cardPayment.getCardNumber());
       // cardPaymentDTO.setCardType(cardTypeMapper.entityToDto(cardPayment.getCardType()));
        return cardPaymentDTO;
    }

}
