package com.example.CarInsurance.service.classes;

import com.example.CarInsurance.converter.dto.CityDTO;
import com.example.CarInsurance.converter.dto.CountryDTO;
import com.example.CarInsurance.converter.dto.ZipDTO;
import com.example.CarInsurance.mapper.person.CityMapper;
import com.example.CarInsurance.mapper.person.CountryMapper;
import com.example.CarInsurance.mapper.person.ZipMapper;
import com.example.CarInsurance.model.person.City;
import com.example.CarInsurance.model.person.Country;
import com.example.CarInsurance.model.person.Zip;
import com.example.CarInsurance.repository.CityRepository;
import com.example.CarInsurance.repository.CountryRepository;
import com.example.CarInsurance.service.interfaces.CityService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
@Service
public class CityServiceImpl implements CityService {

    @Autowired
    CityRepository cityRepository;

    @Autowired
    CountryRepository countryRepository;

    @Autowired
    CountryMapper countryMapper;

    @Autowired
    ZipMapper zipMapper;

    @Autowired
    CityMapper cityMapper;
    @Override
    public List<CityDTO> allCities() {

        return cityMapper.entityToDto(cityRepository.findAll());
    }

    @Override

    public List<CityDTO> allCitiesIsNotDeleted() {
        return cityMapper.entityToDto(cityRepository.findByIsDeleted(true));
    }

    @Override
    public void deleteCity(long id) {
        City city = cityRepository.findById(id).get();
        city.setDeleted(true);
        cityRepository.save(city);
    }

    @Override
    public void restoreCity(long id) {
        City city = cityRepository.findById(id).get();
        city.setDeleted(false);
        cityRepository.save(city);
    }
    @Override
    public void saveCity(CityDTO city) {
        city.setIsDeleted("false");
        City newCity =cityMapper.dtoToEntity(city);
        cityRepository.save(newCity);
    }

    @Override
    public CityDTO setCountry(long idCountry, CityDTO city) {
        Country country = countryRepository.findById(idCountry).get();
        CountryDTO countryDTO = countryMapper.entityToDto(country);
        city.setCountry(countryDTO);
        return city;
    }


    @Override
    public List<ZipDTO> getZipsByCity(long id) {
        City city = cityRepository.findById(id).get();
        List<Zip> zips = city.getZips();
        List<ZipDTO> zipsDto = zipMapper.entityToDto(zips);
        return zipsDto;
    }

    @Override
    public CityDTO getCityById(long id) {
        City city = cityRepository.findById(id).get();
        CityDTO cityDTO = cityMapper.entityToDto(city);
        return cityDTO;
    }
    @Override
    public void updateCity(long id, CityDTO city) {
        City newCity = cityRepository.findById(id).get();
        City cityEntity = cityMapper.dtoToEntity(city);
        newCity.setName(cityEntity.getName());
        newCity.setCountry(cityEntity.getCountry());
        cityRepository.save(newCity);
    }


}


