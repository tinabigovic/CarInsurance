package com.example.CarInsurance.mapper.person;

import com.example.CarInsurance.converter.dto.AddressDTO;
import com.example.CarInsurance.mapper.BaseMapper;
import com.example.CarInsurance.model.person.Address;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class AddressMapper implements BaseMapper<Address, AddressDTO> {

    @Autowired
    ZipMapper zipMapper;

    @Autowired
    CityMapper cityMapper;

    @Override
    public Address dtoToEntity(AddressDTO addressDTO) {
        if(addressDTO == null){
            return null;
        }
        Address address = new Address();
        if(addressDTO.getId() != null){
            address.setId(addressDTO.getId());
        }
        address.setStreet(addressDTO.getStreet());
        address.setStreetNumber(addressDTO.getStreetNumber());
        address.setZip(zipMapper.dtoToEntity(addressDTO.getZip()));
        address.setCity(cityMapper.dtoToEntity(addressDTO.getCity()));
        if (addressDTO.getIsDeleted().equals("true")) {
            address.setDeleted(true);
        } else {
            address.setDeleted(false);
        }
        return address;
    }

    @Override
    public AddressDTO entityToDto(Address address) {
        if (address == null){
            return null;
        }
        AddressDTO addressDTO = new AddressDTO();

        addressDTO.setId(address.getId());
        addressDTO.setStreet(address.getStreet());
        addressDTO.setStreetNumber(address.getStreetNumber());
        addressDTO.setZip(zipMapper.entityToDto(address.getZip()));
        addressDTO.setCity(cityMapper.entityToDto(address.getCity()));
        if(address.isDeleted() == true){
            addressDTO.setIsDeleted("true");
        }else{
            addressDTO.setIsDeleted("false");
        }
        return addressDTO;
    }

}
