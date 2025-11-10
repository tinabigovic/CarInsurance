package com.example.CarInsurance.service.classes;

import com.example.CarInsurance.converter.dto.SubscriberRoleDTO;
import com.example.CarInsurance.mapper.person.SubscriberRoleMapper;
import com.example.CarInsurance.repository.SubscriberRoleRepository;
import com.example.CarInsurance.service.interfaces.SubscriberRoleService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class SubscriberRoleServiceImpl implements SubscriberRoleService {

    @Autowired
    SubscriberRoleRepository subscriberRoleRepository;

    @Autowired
    SubscriberRoleMapper subscriberRoleMapper;

    @Override
    public List<SubscriberRoleDTO> all() {
        return subscriberRoleMapper.entityToDto(subscriberRoleRepository.findAll());
    }
}
