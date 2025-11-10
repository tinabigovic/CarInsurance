package com.example.CarInsurance.service.classes;

import com.example.CarInsurance.converter.dto.CardTypeDTO;
import com.example.CarInsurance.converter.dto.PaymentDTO;
import com.example.CarInsurance.mapper.payment.CardTypeMapper;
import com.example.CarInsurance.model.payment.*;
import com.example.CarInsurance.model.proposal.Policy;
import com.example.CarInsurance.model.proposal.Proposal;
import com.example.CarInsurance.repository.*;
import com.example.CarInsurance.service.interfaces.PaymentService;
import com.example.CarInsurance.service.interfaces.PolicyRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;


import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;

@Service
public class PaymentServiceImpl implements PaymentService {
    @Autowired
    ProposalRepository proposalRepository;
    @Autowired
    PaymentModeRepository paymentModeRepository;
    @Autowired
    PolicyRepository policyRepository;
    @Autowired
    PaymentRepository paymentRepository;
    @Autowired
    CardTypeRepository cardTypeRepository;
    @Autowired
    CardTypeMapper cardTypeMapper;
    @Autowired
    BankPaymentRepository bankPaymentRepository;
    @Autowired
    CardPaymentRepository cardPaymentRepository;
    @Autowired
    ChequePaymentRepository chequePaymentRepository;
    @Override
    public void pay(PaymentDTO paymentDTO) {
        Proposal proposal = proposalRepository.findById(paymentDTO.getProposalId()).get();
        Payment p = new Payment();
        PaymentMode paymentMode = paymentModeRepository.findById(paymentDTO.getPaymentModeId()).get();
        p.setPaymentMode(paymentMode);
        Policy policy = new Policy();
        policy.setProposal(proposal);
        policy.setAmount(proposal.getAmount());
        policy.setMoneyReceivedDate(LocalDateTime.now());
        policy.setDateSigned(proposal.getCreationDate());
        policyRepository.save(policy);
        p.setPolicy(policy);
        paymentRepository.save(p);
        if(paymentMode.getName().equals("Bank")){
            System.out.println("bank");
            BankPayment bankPayment = new BankPayment();
            bankPayment.setBankName(paymentDTO.getBankPayment().getBankName());
            bankPayment.setTransactionNo(paymentDTO.getBankPayment().getTransactionNo());
            bankPayment.setPayment(p);
            bankPaymentRepository.save(bankPayment);
        }else if(paymentMode.getName().equals("Card")){
            CardPayment cardPayment = new CardPayment();
            cardPayment.setCardHolder(paymentDTO.getCardPayment().getCardHolder());
            cardPayment.setCardNumber(paymentDTO.getCardPayment().getCardNumber());
            cardPayment.setCardType(cardTypeRepository.findById(paymentDTO.getCardPayment().getCardTypeId()).get());
            cardPayment.setPayment(p);
            cardPaymentRepository.save(cardPayment);
        }else {
            ChequePayment chequePayment = new ChequePayment();
            chequePayment.setChequeNo(paymentDTO.getChequePayment().getChequeNo());
            DateTimeFormatter dtf = DateTimeFormatter.ofPattern("yyyy-MM-dd");
            LocalDateTime time = LocalDate.parse(paymentDTO.getChequePayment().getChequeDate(),dtf).atStartOfDay();
            chequePayment.setChequeDate(time);
            chequePayment.setPayment(p);
            chequePaymentRepository.save(chequePayment);
        }
        proposal.setPolicy(policy);
        proposalRepository.save(proposal);
    }

    @Override
    public List<CardTypeDTO> allCardTypes() {
        return cardTypeMapper.entityToDto(cardTypeRepository.findAll());
    }
}
