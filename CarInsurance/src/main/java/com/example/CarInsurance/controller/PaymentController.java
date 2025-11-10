package com.example.CarInsurance.controller;

import com.example.CarInsurance.converter.dto.CardTypeDTO;
import com.example.CarInsurance.converter.dto.PaymentDTO;
import com.example.CarInsurance.service.interfaces.PaymentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@CrossOrigin(origins = "http://localhost:3000")
@RequestMapping(value = "/payment")
public class PaymentController {

    @Autowired
    PaymentService paymentService;

    @PostMapping
    public ResponseEntity<?> savePayment (@RequestBody PaymentDTO payment){
        paymentService.pay(payment);
        return new ResponseEntity<>("payment je dodat", HttpStatus.OK);
    }

    @GetMapping
    public ResponseEntity<?> getCardTypes (){
        List<CardTypeDTO> list = new ArrayList<>();
        list = paymentService.allCardTypes();
        return new ResponseEntity<>(list,HttpStatus.OK);
    }
}
