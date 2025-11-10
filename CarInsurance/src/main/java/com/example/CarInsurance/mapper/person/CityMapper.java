package com.example.CarInsurance.mapper.person;

import com.example.CarInsurance.converter.dto.CityDTO;
import com.example.CarInsurance.mapper.BaseMapper;
import com.example.CarInsurance.model.person.City;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class CityMapper implements BaseMapper<City, CityDTO> {

    @Autowired
    CountryMapper countryMapper;

    @Override
    public City dtoToEntity(CityDTO cityDto) {
        if(cityDto == null){
            return null;
        }
        City city = new City();
        if(cityDto.getId() != null){
            city.setId(cityDto.getId());
        }
        city.setName(cityDto.getName());
        city.setCountry(countryMapper.dtoToEntity(cityDto.getCountry()));
        if (cityDto.getIsDeleted().equals("true")) {
            city.setDeleted(true);
        } else {
            city.setDeleted(false);
        }
        return city;
    }

    @Override
    public CityDTO entityToDto(City city) {
        if (city==null){
            return null;
        }
        CityDTO cityDTO = new CityDTO();
        cityDTO.setId(city.getId());
        cityDTO.setName(city.getName());
        cityDTO.setCountry(countryMapper.entityToDto(city.getCountry()));
        if(city.isDeleted() == true){
            cityDTO.setIsDeleted("true");
        }else{
            cityDTO.setIsDeleted("false");
        }
        return cityDTO;
    }
}
