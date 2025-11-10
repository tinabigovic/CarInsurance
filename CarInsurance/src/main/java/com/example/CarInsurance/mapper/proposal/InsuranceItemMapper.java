package com.example.CarInsurance.mapper.proposal;

import com.example.CarInsurance.converter.dto.InsuranceItemDTO;
import com.example.CarInsurance.mapper.BaseMapper;
import com.example.CarInsurance.model.proposal.InsuranceItem;
import org.springframework.stereotype.Component;

@Component
public class InsuranceItemMapper implements BaseMapper<InsuranceItem, InsuranceItemDTO> {
    @Override
    public InsuranceItem dtoToEntity(InsuranceItemDTO dto) {
        InsuranceItem insuranceItem = new InsuranceItem();
        insuranceItem.setId(dto.getId());
        insuranceItem.setName(dto.getName());
        insuranceItem.setOptional(dto.isOptional());
        insuranceItem.setFranchisePercentage(dto.getFranchisePercentage());
        insuranceItem.setAmount(dto.getAmount());
        return insuranceItem;
    }

    @Override
    public InsuranceItemDTO entityToDto(InsuranceItem entity) {
        InsuranceItemDTO insuranceItemDTO = new InsuranceItemDTO();
        insuranceItemDTO.setId(entity.getId());
        insuranceItemDTO.setName(entity.getName());
        insuranceItemDTO.setOptional(entity.isOptional());
        insuranceItemDTO.setFranchisePercentage(entity.getFranchisePercentage());
        insuranceItemDTO.setAmount(entity.getAmount());
        return insuranceItemDTO;
    }
}
