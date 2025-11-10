package com.example.CarInsurance.mapper.payment;

import com.example.CarInsurance.converter.dto.BankPaymentDTO;
import com.example.CarInsurance.mapper.BaseMapper;
import com.example.CarInsurance.model.payment.BankPayment;
import org.springframework.stereotype.Component;

@Component
public class BankPaymentMapper implements BaseMapper<BankPayment, BankPaymentDTO> {

    @Override
    public BankPayment dtoToEntity(BankPaymentDTO bankPaymentDTO) {
        if(bankPaymentDTO == null){
            return null;
        }
        BankPayment bankPayment = new BankPayment();
        bankPayment.setId(bankPaymentDTO.getId());
        bankPayment.setBankName(bankPaymentDTO.getBankName());
        bankPayment.setTransactionNo(bankPaymentDTO.getTransactionNo());
        return bankPayment;
    }

    @Override
    public BankPaymentDTO entityToDto(BankPayment bankPayment) {
        if (bankPayment == null){
            return null;
        }
        BankPaymentDTO bankPaymentDTO = new BankPaymentDTO();
        bankPaymentDTO.setId(bankPayment.getId());
        bankPaymentDTO.setBankName(bankPayment.getBankName());
        bankPaymentDTO.setTransactionNo(bankPayment.getTransactionNo());
        return bankPaymentDTO;
    }
}
