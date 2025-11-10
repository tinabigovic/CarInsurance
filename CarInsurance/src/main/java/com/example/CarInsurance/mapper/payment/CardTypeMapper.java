package com.example.CarInsurance.mapper.payment;

import com.example.CarInsurance.converter.dto.CardTypeDTO;
import com.example.CarInsurance.mapper.BaseMapper;
import com.example.CarInsurance.model.payment.CardType;
import org.springframework.stereotype.Component;

@Component
public class CardTypeMapper implements BaseMapper<CardType, CardTypeDTO> {


    @Override
    public CardType dtoToEntity(CardTypeDTO cardTypeDTO) {
        if(cardTypeDTO == null){
            return null;
        }
        CardType cardType = new CardType();
        cardType.setId(cardTypeDTO.getId());
        cardType.setName(cardTypeDTO.getName());
        return cardType;
    }

    @Override
    public CardTypeDTO entityToDto(CardType cardType) {
        if (cardType == null){
            return null;
        }
        CardTypeDTO cardTypeDTO = new CardTypeDTO();
        cardTypeDTO.setId(cardType.getId());
        cardTypeDTO.setName(cardType.getName());
        return cardTypeDTO;
    }
}
