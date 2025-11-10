package com.example.CarInsurance.service.interfaces;

import com.example.CarInsurance.converter.dto.DriverDTO;
import java.util.List;

public interface DriverService {

    public List<DriverDTO> allDrivers();

    public List<DriverDTO> getSearchedDrivers(String findText);
}
