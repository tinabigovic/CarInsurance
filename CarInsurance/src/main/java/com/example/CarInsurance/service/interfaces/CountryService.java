package com.example.CarInsurance.service.interfaces;


import com.example.CarInsurance.converter.dto.CityDTO;
import com.example.CarInsurance.converter.dto.CountryDTO;

import java.util.List;

public interface CountryService {


    public List<CountryDTO> allCountry();

    public List<CountryDTO> allCountryIsNotDeleted();

    public void deleteCountry(long id);

    public void restoreCountry(long id);

    public void saveCountry(CountryDTO country);

    public void updateCountry(long id, CountryDTO country);

    public CountryDTO getCountryById(long id);
    public List<CityDTO> getCitiesByCountry(long id);

}
