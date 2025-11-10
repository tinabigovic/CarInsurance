package com.example.CarInsurance.service.interfaces;

import com.example.CarInsurance.converter.dto.CardTypeDTO;
import com.example.CarInsurance.converter.dto.PaymentDTO;

import java.util.List;

public interface PaymentService {

    public void pay(PaymentDTO payment);

    public List<CardTypeDTO> allCardTypes ();
}
