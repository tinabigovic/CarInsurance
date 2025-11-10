package com.example.CarInsurance.mapper.payment;

import com.example.CarInsurance.converter.dto.PaymentModeDTO;
import com.example.CarInsurance.mapper.BaseMapper;
import com.example.CarInsurance.model.payment.PaymentMode;
import org.springframework.stereotype.Component;

@Component
public class PaymentModeMapper implements BaseMapper<PaymentMode, PaymentModeDTO> {

    @Override
    public PaymentMode dtoToEntity(PaymentModeDTO paymentModeDTO) {
        if(paymentModeDTO == null){
            return null;
        }
        PaymentMode paymentMode = new PaymentMode();
        paymentMode.setId(paymentModeDTO.getId());
        paymentMode.setName(paymentModeDTO.getName());
        return paymentMode;
    }

    @Override
    public PaymentModeDTO entityToDto(PaymentMode paymentMode) {
        if (paymentMode == null){
            return null;
        }
        PaymentModeDTO paymentModeDTO = new PaymentModeDTO();
        paymentModeDTO.setId(paymentMode.getId());
        paymentModeDTO.setName(paymentMode.getName());
        return paymentModeDTO;
    }

}
