package com.example.CarInsurance.service.interfaces;

import com.example.CarInsurance.converter.dto.AddressDTO;


import java.util.List;

public interface AddressService {

    public List<AddressDTO> allAdresses();
    public List<AddressDTO> allAdressesIsNotDeleted();
    public void deleteAddress(long id);
    public void restoreAddress(long id);
    public void saveAddress(AddressDTO address);
    public AddressDTO getAddressById(long id);
    public void updateAddress(long id, AddressDTO address);
    public List<AddressDTO> getByCityId(Long cityId);
}
