package com.example.CarInsurance.mapper.proposal;

import com.example.CarInsurance.converter.dto.InsurancePlanDTO;
import com.example.CarInsurance.mapper.BaseMapper;
import com.example.CarInsurance.model.proposal.InsuranceItem;
import com.example.CarInsurance.model.proposal.InsurancePlan;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class InsurancePlanMapper implements BaseMapper<InsurancePlan, InsurancePlanDTO> {

    @Autowired
    InsuranceItemMapper insuranceItemMapper;

    @Override
    public InsurancePlan dtoToEntity(InsurancePlanDTO dto) {
        InsurancePlan insurancePlan = new InsurancePlan();
        insurancePlan.setId(dto.getId());
        insurancePlan.setName(dto.getName());
        insurancePlan.setPremium(dto.isPremium());
        if (dto.getIsDeleted().equals("true")) {
            insurancePlan.setDeleted(true);
        } else {
            insurancePlan.setDeleted(false);
        }
        insurancePlan.setInsuranceItems(insuranceItemMapper.dtoToEntity(dto.getInsuranceItems()));
        return insurancePlan;
    }

    @Override
    public InsurancePlanDTO entityToDto(InsurancePlan entity) {
        InsurancePlanDTO insurancePlanDTO = new InsurancePlanDTO();
        insurancePlanDTO.setId(entity.getId());
        insurancePlanDTO.setName(entity.getName());
        insurancePlanDTO.setPremium(entity.isPremium());
        if (entity.isDeleted()) {
            insurancePlanDTO.setIsDeleted("true");
        } else {
            insurancePlanDTO.setIsDeleted("false");
        }
        insurancePlanDTO.setInsuranceItems(insuranceItemMapper.entityToDto(entity.getInsuranceItems()));
        double total = 0;
        for (InsuranceItem i : entity.getInsuranceItems()) {
            total += i.getAmount();
        }
        insurancePlanDTO.setTotalAmount(total);
        return insurancePlanDTO;
    }
}
