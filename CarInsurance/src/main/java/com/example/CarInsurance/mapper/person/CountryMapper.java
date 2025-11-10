package com.example.CarInsurance.mapper.person;

import com.example.CarInsurance.converter.dto.CountryDTO;
import com.example.CarInsurance.mapper.BaseMapper;
import com.example.CarInsurance.model.person.Country;
import org.springframework.stereotype.Component;

@Component
public class CountryMapper implements BaseMapper<Country, CountryDTO> {

    @Override
    public Country dtoToEntity(CountryDTO countryDTO) {
        if(countryDTO == null){
            return null;
        }
        Country country = new Country();
        if(countryDTO.getId() != null){
            country.setId(countryDTO.getId());
        }
        country.setName(countryDTO.getName());
        if(countryDTO.getIsDeleted().equals("true")){
            country.setDeleted(true);
        } else {
            country.setDeleted(false);
        }
        return country;
    }

    @Override
    public CountryDTO entityToDto(Country country) {
        if (country == null){
            return null;
        }
        CountryDTO countryDTO = new CountryDTO();
        countryDTO.setId(country.getId());
        countryDTO.setName(country.getName());
        if(country.isDeleted() == true){
            countryDTO.setIsDeleted("true");
        }else {
            countryDTO.setIsDeleted("false");
        }
        return countryDTO;
    }
}
