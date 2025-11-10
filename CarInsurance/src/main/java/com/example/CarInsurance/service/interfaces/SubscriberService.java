package com.example.CarInsurance.service.interfaces;

import com.example.CarInsurance.converter.dto.SubscriberDTO;

import java.util.List;

public interface SubscriberService {

    public List<SubscriberDTO> allSubscribers();
    public SubscriberDTO setAddressForSubscriber(Long subscriberId, Long addressId);
    public SubscriberDTO createSubscriber();
    public List<SubscriberDTO> getSearchedSubscribers(String findText);
}
