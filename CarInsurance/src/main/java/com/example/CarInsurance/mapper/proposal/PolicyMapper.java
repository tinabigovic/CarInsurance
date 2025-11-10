package com.example.CarInsurance.mapper.proposal;

import com.example.CarInsurance.converter.dto.PolicyDTO;
import com.example.CarInsurance.mapper.BaseMapper;
import com.example.CarInsurance.model.proposal.Policy;
import org.springframework.stereotype.Component;

@Component
public class PolicyMapper implements BaseMapper<Policy, PolicyDTO> {

    @Override
    public Policy dtoToEntity(PolicyDTO policyDTO) {
        if(policyDTO == null){
            return null;
        }
        Policy policy = new Policy();
        policy.setId(policyDTO.getId());
        policy.setDateSigned(policyDTO.getDateSigned());
        policy.setMoneyReceivedDate(policyDTO.getMoneyReceivedDate());
        policy.setAmount(policyDTO.getAmount());
        return policy;
    }

    @Override
    public PolicyDTO entityToDto(Policy policy) {
        if(policy == null){
            return null;
        }
        PolicyDTO policyDTO = new PolicyDTO();
        policyDTO.setId(policy.getId());
        policyDTO.setDateSigned(policy.getDateSigned());
        policyDTO.setMoneyReceivedDate(policy.getMoneyReceivedDate());
        policyDTO.setAmount(policy.getAmount());
        return policyDTO;
    }
}
