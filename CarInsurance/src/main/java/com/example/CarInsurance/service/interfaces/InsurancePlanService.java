package com.example.CarInsurance.service.interfaces;

import com.example.CarInsurance.converter.dto.InsurancePlanDTO;

import java.util.List;

public interface InsurancePlanService {
    public List<InsurancePlanDTO> getBasicPlans();
    public List<InsurancePlanDTO> getPremiumPlans();

}
