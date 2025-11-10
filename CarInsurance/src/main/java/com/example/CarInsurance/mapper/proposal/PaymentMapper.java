package com.example.CarInsurance.mapper.proposal;

import com.example.CarInsurance.converter.dto.PaymentDTO;
import com.example.CarInsurance.converter.dto.*;
import com.example.CarInsurance.mapper.BaseMapper;
import com.example.CarInsurance.mapper.payment.BankPaymentMapper;
import com.example.CarInsurance.mapper.payment.CardPaymentMapper;
import com.example.CarInsurance.mapper.payment.ChequePaymentMapper;
import com.example.CarInsurance.mapper.payment.PaymentModeMapper;
import com.example.CarInsurance.model.payment.Payment;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class PaymentMapper implements BaseMapper<Payment, PaymentDTO> {


    @Autowired
    ChequePaymentMapper chequePaymentMapper;

    @Autowired
    CardPaymentMapper cardPaymentMapper;

    @Autowired
    BankPaymentMapper bankPaymentMapper;

    @Autowired
    PaymentModeMapper paymentModeMapper;

    @Autowired
    PolicyMapper policyMapper;

    @Override
    public Payment dtoToEntity(PaymentDTO paymentDTO) {
        if(paymentDTO == null){
            return null;
        }
        Payment payment = new Payment();
//        payment.setId(paymentDTO.getId());
//        if (paymentDTO.getPaymentMode().getName().equals("Cheque")) {
//            payment.setChequePayment(chequePaymentMapper.dtoToEntity(paymentDTO.getChequePayment()));
//        } else if (paymentDTO.getPaymentMode().getName().equals("Card")) {
//            payment.setCardPayment(cardPaymentMapper.dtoToEntity(paymentDTO.getCardPayment()));
//        } else if (paymentDTO.getPaymentMode().getName().equals("Bank")) {
//            payment.setBankPayment(bankPaymentMapper.dtoToEntity(paymentDTO.getBankPayment()));
//        }
//        payment.setPaymentMode(paymentModeMapper.dtoToEntity(paymentDTO.getPaymentMode()));
//        payment.setPolicy(policyMapper.dtoToEntity(paymentDTO.getPolicy()));
        return payment;
    }

    @Override
    public PaymentDTO entityToDto(Payment payment) {
        if(payment == null){
            return null;
        }
        PaymentDTO paymentDTO = new PaymentDTO();
//        paymentDTO.setId(paymentDTO.getId());
//        paymentDTO.setChequePayment(chequePaymentMapper.entityToDto(payment.getChequePayment()));
//        paymentDTO.setCardPayment(cardPaymentMapper.entityToDto(payment.getCardPayment()));
//        paymentDTO.setBankPayment(bankPaymentMapper.entityToDto(payment.getBankPayment()));
//        paymentDTO.setPaymentMode(paymentModeMapper.entityToDto(payment.getPaymentMode()));
//        paymentDTO.setPolicy(policyMapper.entityToDto(payment.getPolicy()));
        return paymentDTO;
    }
}
