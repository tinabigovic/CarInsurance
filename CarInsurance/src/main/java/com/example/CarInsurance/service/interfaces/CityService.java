package com.example.CarInsurance.service.interfaces;

import com.example.CarInsurance.converter.dto.CityDTO;
import com.example.CarInsurance.converter.dto.ZipDTO;


import java.util.List;

public interface CityService {

    public List<CityDTO> allCities();
    public List<CityDTO> allCitiesIsNotDeleted();
    public void deleteCity(long id);
    public void restoreCity(long id);
    public void updateCity(long id, CityDTO city);
    public CityDTO getCityById(long id);
    public void saveCity(CityDTO city);
    public CityDTO setCountry(long idCountry,CityDTO city);
    public List<ZipDTO> getZipsByCity (long id);

}
