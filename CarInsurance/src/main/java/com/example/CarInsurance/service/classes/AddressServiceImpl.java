package com.example.CarInsurance.service.classes;

import com.example.CarInsurance.converter.dto.AddressDTO;
import com.example.CarInsurance.mapper.person.AddressMapper;

import com.example.CarInsurance.model.person.Address;
import com.example.CarInsurance.repository.AddressRepository;

import com.example.CarInsurance.service.interfaces.AddressService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AddressServiceImpl implements AddressService {

   @Autowired
    AddressRepository addressRepository;

   @Autowired
    AddressMapper addressMapper;
    @Override
    public List<AddressDTO> allAdresses() {
        return addressMapper.entityToDto(addressRepository.findAll());
    }

    @Override
    public List<AddressDTO> allAdressesIsNotDeleted() {
        return addressMapper.entityToDto(addressRepository.findByIsDeleted(false));
    }

    @Override
    public void deleteAddress(long id) {
        Address addressDelete = addressRepository.findById(id).get();
        addressDelete.setDeleted(true);
        addressRepository.save(addressDelete);
    }

    @Override
    public void restoreAddress(long id) {
        Address addressDelete = addressRepository.findById(id).get();
        addressDelete.setDeleted(false);
        addressRepository.save(addressDelete);
    }

    @Override
    public void saveAddress(AddressDTO address) {
        address.setIsDeleted("false");
        Address newAddress = addressMapper.dtoToEntity(address);
        addressRepository.save(newAddress);
    }

    @Override
    public AddressDTO getAddressById(long id) {
        Address address = addressRepository.findById(id).get();
        AddressDTO addressDTO = addressMapper.entityToDto(address);
        return addressDTO;
    }

    @Override
    public void updateAddress(long id, AddressDTO address) {
        Address newAddress = addressRepository.findById(id).get();
        Address addressEntity = addressMapper.dtoToEntity(address);
        newAddress.setStreet(addressEntity.getStreet());
        newAddress.setStreetNumber(addressEntity.getStreetNumber());
        newAddress.setCity(addressEntity.getCity());
        newAddress.setZip(addressEntity.getZip());
        addressRepository.save(newAddress);
    }

    @Override
    public List<AddressDTO> getByCityId(Long cityId) {
        return addressMapper.entityToDto(addressRepository.getByCityId(cityId));
    }
}
