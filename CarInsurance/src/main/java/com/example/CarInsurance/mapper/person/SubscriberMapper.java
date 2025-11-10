package com.example.CarInsurance.mapper.person;

import com.example.CarInsurance.converter.dto.SubscriberDTO;
import com.example.CarInsurance.mapper.BaseMapper;
import com.example.CarInsurance.model.person.Subscriber;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

@Component
public class SubscriberMapper implements BaseMapper<Subscriber, SubscriberDTO> {

    @Autowired
    SubscriberRoleMapper subscriberRoleMapper;

    @Autowired
    ContactMapper contactMapper;

    @Autowired
    AddressMapper addressMapper;

    @Override
    public Subscriber dtoToEntity(SubscriberDTO subscriberDTO) {
        if(subscriberDTO == null){
            return null;
        }
        Subscriber subscriber = new Subscriber();
        subscriber.setId(subscriberDTO.getId());
        subscriber.setFirstName(subscriberDTO.getFirstName());
        subscriber.setLastName(subscriberDTO.getLastName());
        subscriber.setJmbg(subscriberDTO.getJmbg());
        if (subscriberDTO.getBirth() != null) {
            DateTimeFormatter dtf = DateTimeFormatter.ofPattern("yyyy-MM-dd");
            LocalDateTime time = LocalDate.parse(subscriberDTO.getBirth(), dtf).atStartOfDay();
            subscriber.setBirth(time);
        }
        subscriber.setGender(subscriberDTO.getGender());
        subscriber.setMaritalStatus(subscriberDTO.getMaritalStatus());
        subscriber.setSubscriberRole(subscriberRoleMapper.dtoToEntity(subscriberDTO.getSubscriberRole()));
        subscriber.setContact(contactMapper.dtoToEntity(subscriberDTO.getContact()));
        subscriber.setAddress(addressMapper.dtoToEntity(subscriberDTO.getAddress()));
        return subscriber;
    }

    @Override
    public SubscriberDTO entityToDto(Subscriber subscriber) {
        if (subscriber==null){
            return null;
        }
        SubscriberDTO subscriberDTO = new SubscriberDTO();
        subscriberDTO.setId(subscriber.getId());
        subscriberDTO.setFirstName(subscriber.getFirstName());
        subscriberDTO.setLastName(subscriber.getLastName());
        subscriberDTO.setJmbg(subscriber.getJmbg());
        if (subscriber.getBirth() != null) {
            DateTimeFormatter dtf = DateTimeFormatter.ofPattern("yyyy-MM-dd");
            subscriberDTO.setBirth(subscriber.getBirth().format(dtf));
        }
        subscriberDTO.setGender(subscriber.getGender());
        subscriberDTO.setMaritalStatus(subscriber.getMaritalStatus());
        subscriberDTO.setSubscriberRole(subscriberRoleMapper.entityToDto(subscriber.getSubscriberRole()));
        subscriberDTO.setContact(contactMapper.entityToDto(subscriber.getContact()));
        subscriberDTO.setAddress(addressMapper.entityToDto(subscriber.getAddress()));
        return subscriberDTO;
    }


}
