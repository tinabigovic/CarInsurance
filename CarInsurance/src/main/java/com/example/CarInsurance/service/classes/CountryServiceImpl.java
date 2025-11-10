package com.example.CarInsurance.service.classes;


import com.example.CarInsurance.converter.dto.CityDTO;
import com.example.CarInsurance.converter.dto.CountryDTO;
import com.example.CarInsurance.mapper.person.CityMapper;
import com.example.CarInsurance.mapper.person.CountryMapper;
import com.example.CarInsurance.model.person.City;
import com.example.CarInsurance.model.person.Country;

import com.example.CarInsurance.repository.CountryRepository;
import com.example.CarInsurance.service.interfaces.CountryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;


import java.util.List;

@Service
public class CountryServiceImpl implements CountryService {

    @Autowired
    CountryMapper countryMapper;

    @Autowired
    CityMapper cityMapper;


    @Autowired
    CountryRepository countryRepository;


    @Override
    public List<CountryDTO> allCountry() {
        return countryMapper.entityToDto(countryRepository.findAll());
    }

    @Override
    public List<CountryDTO> allCountryIsNotDeleted() {
        return null;
    }

    @Override
    public void deleteCountry(long id) {
        Country country = countryRepository.findById(id).get();
        country.setDeleted(true);
        countryRepository.save(country);
    }

    @Override
    public void restoreCountry(long id) {
        Country country = countryRepository.findById(id).get();
        country.setDeleted(false);
        countryRepository.save(country);
    }

    @Override
    public void saveCountry(CountryDTO country) {
        country.setIsDeleted("false");
        Country newCountry = countryMapper.dtoToEntity(country);
        countryRepository.save(newCountry);
    }

    @Override
    public void updateCountry(long id, CountryDTO country) {
        Country newCountry = countryRepository.findById(id).get();
        Country countryEntity = countryMapper.dtoToEntity(country);
        newCountry.setName(countryEntity.getName());
        countryRepository.save(newCountry);
    }

    @Override
    public CountryDTO getCountryById(long id) {
        Country country = countryRepository.findById(id).get();
        CountryDTO countryDTO = countryMapper.entityToDto(country);
        return countryDTO;
    }

    @Override
    public List<CityDTO> getCitiesByCountry(long id) {
        Country country = countryRepository.findById(id).get();
        List<City> cities = country.getCities();
        List<CityDTO> citiesDTO = cityMapper.entityToDto(cities);
        return  citiesDTO;
    }



}
