package com.example.CarInsurance.controller;

import com.example.CarInsurance.converter.dto.InsurancePlanDTO;
import com.example.CarInsurance.service.interfaces.InsurancePlanService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@CrossOrigin(origins = "http://localhost:3000")
@RequestMapping(value = "/insurancePlans")
public class InsurancePlanController {

    @Autowired
    InsurancePlanService insurancePlanService;

    @GetMapping("/basic")
    public ResponseEntity<?> getBasicPlans (){
        List<InsurancePlanDTO> basicInsPlans = insurancePlanService.getBasicPlans();
        return new ResponseEntity<>(basicInsPlans, HttpStatus.OK);
    }

    @GetMapping("/premium")
    public ResponseEntity<?> getPremiumPlans (){
        List<InsurancePlanDTO> premiumInsPlans = insurancePlanService.getPremiumPlans();
        return new ResponseEntity<>(premiumInsPlans, HttpStatus.OK);
    }
}
