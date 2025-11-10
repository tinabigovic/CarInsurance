package com.example.CarInsurance.service.classes;

import com.example.CarInsurance.converter.dto.InsurancePlanDTO;
import com.example.CarInsurance.mapper.proposal.InsurancePlanMapper;
import com.example.CarInsurance.model.proposal.InsurancePlan;
import com.example.CarInsurance.repository.InsurancePlanRepository;
import com.example.CarInsurance.service.interfaces.InsurancePlanService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class InsurancePlanServiceImpl implements InsurancePlanService {

    @Autowired
    InsurancePlanRepository insurancePlanRepository;

    @Autowired
    InsurancePlanMapper insurancePlanMapper;

    @Override
    public List<InsurancePlanDTO> getBasicPlans() {
        List<InsurancePlan> lista = insurancePlanRepository.basicPlans();
        System.out.println(lista.size());
        for (InsurancePlan p : lista)
        System.out.println(p.getInsuranceItems().size() + " = itemi");
        return insurancePlanMapper.entityToDto(insurancePlanRepository.basicPlans());
    }

    @Override
    public List<InsurancePlanDTO> getPremiumPlans() {
        return insurancePlanMapper.entityToDto(insurancePlanRepository.premiumPlans());
    }
}
