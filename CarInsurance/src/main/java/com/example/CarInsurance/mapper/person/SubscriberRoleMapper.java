package com.example.CarInsurance.mapper.person;

import com.example.CarInsurance.converter.dto.SubscriberRoleDTO;
import com.example.CarInsurance.mapper.BaseMapper;
import com.example.CarInsurance.model.person.SubscriberRole;
import org.springframework.stereotype.Component;

@Component
public class SubscriberRoleMapper implements BaseMapper<SubscriberRole, SubscriberRoleDTO> {

    @Override
    public SubscriberRole dtoToEntity(SubscriberRoleDTO subscriberRoleDTO) {
        if(subscriberRoleDTO == null){
            return null;
        }
        SubscriberRole subscriberRole = new SubscriberRole();
        subscriberRole.setId(subscriberRoleDTO.getId());
        subscriberRole.setName(subscriberRole.getName());
        return subscriberRole;
    }

    @Override
    public SubscriberRoleDTO entityToDto(SubscriberRole subscriberRole) {
        if (subscriberRole==null){
            return null;
        }
        SubscriberRoleDTO subscriberRoleDTO = new SubscriberRoleDTO();
        subscriberRoleDTO.setId(subscriberRole.getId());
        subscriberRoleDTO.setName(subscriberRole.getName());
        return subscriberRoleDTO;
    }

}
