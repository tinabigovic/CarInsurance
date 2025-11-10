package com.example.CarInsurance.mapper.payment;

import com.example.CarInsurance.converter.dto.ChequePaymentDTO;
import com.example.CarInsurance.mapper.BaseMapper;
import com.example.CarInsurance.model.payment.ChequePayment;
import org.springframework.stereotype.Component;

@Component
public class ChequePaymentMapper implements BaseMapper<ChequePayment, ChequePaymentDTO> {

    @Override
    public ChequePayment dtoToEntity(ChequePaymentDTO chequePaymentDTO) {
        if(chequePaymentDTO == null){
            return null;
        }
        ChequePayment chequePayment = new ChequePayment();
        chequePayment.setId(chequePaymentDTO.getId());
        chequePayment.setChequeNo(chequePaymentDTO.getChequeNo());
      //  chequePayment.setChequeDate(chequePaymentDTO.getChequeDate());
        return chequePayment;
    }

    @Override
    public ChequePaymentDTO entityToDto(ChequePayment chequePayment) {
        if (chequePayment == null){
            return null;
        }
        ChequePaymentDTO chequePaymentDTO = new ChequePaymentDTO();
        chequePaymentDTO.setId(chequePayment.getId());
        chequePaymentDTO.setChequeNo(chequePayment.getChequeNo());
       // chequePaymentDTO.setChequeDate(chequePayment.getChequeDate());
        return chequePaymentDTO;
    }

}
