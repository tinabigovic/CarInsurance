package com.example.CarInsurance.service.classes;

import com.example.CarInsurance.converter.dto.SubscriberDTO;
import com.example.CarInsurance.mapper.person.SubscriberMapper;
import com.example.CarInsurance.model.person.*;
import com.example.CarInsurance.repository.AddressRepository;
import com.example.CarInsurance.repository.SubscriberRepository;
import com.example.CarInsurance.repository.SubscriberRoleRepository;
import com.example.CarInsurance.service.interfaces.SubscriberService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class SubscriberServiceImpl implements SubscriberService {

    @Autowired
    SubscriberRepository subscriberRepository;

    @Autowired
    SubscriberMapper subscriberMapper;

    @Autowired
    AddressRepository addressRepository;

    @Autowired
    SubscriberRoleRepository subscriberRoleRepository;

    @Override
    public List<SubscriberDTO> allSubscribers() {
        List<SubscriberDTO> list = subscriberMapper.entityToDto(subscriberRepository.findAll());
        return list;
    }

    @Override
    public SubscriberDTO setAddressForSubscriber(Long subscriberId, Long addressId) {
        Subscriber subscriber = subscriberRepository.findById(subscriberId).get();
        Address address = addressRepository.findById(addressId).get();
        subscriber.setAddress(address);
        subscriberRepository.save(subscriber);
        return subscriberMapper.entityToDto(subscriber);
    }

    @Override
    public SubscriberDTO createSubscriber() {
        Subscriber subscriber = new Subscriber();
        subscriberRepository.save(subscriber);
        return subscriberMapper.entityToDto(subscriber);
    }

    @Override
    public List<SubscriberDTO> getSearchedSubscribers(String findText) {
        List<SubscriberDTO> filteredSubscriberDTOList = new ArrayList<>();
        List<Subscriber> subscriberList = subscriberRepository.findAll();
        List<Subscriber> filteredSubscriberList = new ArrayList<>();
        for (Subscriber s : subscriberList) {
            if (s.getJmbg().contains(findText)) {
                filteredSubscriberList.add(s);
            }
        }
        filteredSubscriberDTOList = subscriberMapper.entityToDto(filteredSubscriberList);
        return filteredSubscriberDTOList;
    }

}
