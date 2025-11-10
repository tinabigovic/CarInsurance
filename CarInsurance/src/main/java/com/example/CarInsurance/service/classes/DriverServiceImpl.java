package com.example.CarInsurance.service.classes;

import com.example.CarInsurance.converter.dto.DriverDTO;
import com.example.CarInsurance.mapper.person.DriverMapper;
import com.example.CarInsurance.model.person.Driver;
import com.example.CarInsurance.repository.DriverRepository;
import com.example.CarInsurance.service.interfaces.DriverService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class DriverServiceImpl  implements DriverService {

    @Autowired
    DriverRepository driverRepository;

    @Autowired
    DriverMapper driverMapper;

    @Override
    public List<DriverDTO> allDrivers() {
        List<DriverDTO> list  = driverMapper.entityToDto(driverRepository.findAll());
        return list;
    }

    @Override
    public List<DriverDTO> getSearchedDrivers(String findText) {
        List<Driver> driverList = driverRepository.findAll();
        List<Driver> filteredDriverList = new ArrayList<>();
        for (Driver d : driverList){
            if(d.getJmbg().startsWith(findText)){
                filteredDriverList.add(d);
            }
        }
        List<DriverDTO> filteredDriverListDTO = driverMapper.entityToDto(filteredDriverList);
        return filteredDriverListDTO;
    }
}
