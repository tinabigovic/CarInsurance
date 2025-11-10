package com.example.CarInsurance.mapper.person;

import com.example.CarInsurance.converter.dto.DriverDTO;
import com.example.CarInsurance.mapper.BaseMapper;
import com.example.CarInsurance.model.person.Driver;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

@Component
public class DriverMapper implements BaseMapper<Driver, DriverDTO> {
    @Autowired
    ContactMapper contactMapper;

    @Autowired
    AddressMapper addressMapper;
    @Override
    public Driver dtoToEntity(DriverDTO driverDTO) {
        if(driverDTO == null){
            return null;
        }
        Driver driver = new Driver();
        driver.setId(driverDTO.getId());
        driver.setFirstName(driverDTO.getFirstName());
        driver.setLastName(driverDTO.getLastName());
        driver.setGender(driverDTO.getGender());
        driver.setMaritalStatus(driverDTO.getMaritalStatus());
        driver.setLicenceNum(driverDTO.getLicenceNum());
        driver.setJmbg(driverDTO.getJmbg());
        driver.setYearsInsured(driverDTO.getYearsInsured());
        if (driverDTO.getBirth() != null) {
            DateTimeFormatter dtf = DateTimeFormatter.ofPattern("yyyy-MM-dd");
            LocalDateTime time = LocalDate.parse(driverDTO.getBirth(), dtf).atStartOfDay();
            driver.setBirth(time);
        }
        if (driverDTO.getLicenceObtained() != null) {
            DateTimeFormatter dtf = DateTimeFormatter.ofPattern("yyyy-MM-dd");
            LocalDateTime time = LocalDate.parse(driverDTO.getLicenceObtained(), dtf).atStartOfDay();
            driver.setLicenceObtained(time);
        }
        driver.setContact(contactMapper.dtoToEntity(driverDTO.getContact()));
        driver.setAddress(addressMapper.dtoToEntity(driverDTO.getAddress()));
        return driver;
    }

    @Override
    public DriverDTO entityToDto(Driver driver) {
        if(driver==null){
            return null;
        }
        DriverDTO driverDTO = new DriverDTO();
        driverDTO.setId(driver.getId());
        driverDTO.setFirstName(driver.getFirstName());
        driverDTO.setLastName(driver.getLastName());
        driverDTO.setGender(driver.getGender());
        driverDTO.setMaritalStatus(driver.getMaritalStatus());
        driverDTO.setLicenceNum(driver.getLicenceNum());
        driverDTO.setJmbg(driver.getJmbg());
        driverDTO.setYearsInsured(driver.getYearsInsured());
        if (driver.getBirth() != null) {
            DateTimeFormatter dtf = DateTimeFormatter.ofPattern("yyyy-MM-dd");
            driverDTO.setBirth(driver.getBirth().format(dtf));
        }
        if (driver.getLicenceObtained() != null) {
            DateTimeFormatter dtf = DateTimeFormatter.ofPattern("yyyy-MM-dd");
            driverDTO.setBirth(driver.getLicenceObtained().format(dtf));
        }
        driverDTO.setContact(contactMapper.entityToDto(driver.getContact()));
        driverDTO.setAddress(addressMapper.entityToDto(driver.getAddress()));
        return driverDTO;
    }
}
