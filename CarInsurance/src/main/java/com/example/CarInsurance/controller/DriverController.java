package com.example.CarInsurance.controller;

import com.example.CarInsurance.converter.dto.DriverDTO;
import com.example.CarInsurance.service.interfaces.DriverService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@CrossOrigin(origins = "http://localhost:3000")
@RequestMapping(value = "/drivers")
public class DriverController {

    @Autowired
    DriverService driverService;

    @GetMapping
    public List<DriverDTO> all(){
        return  driverService.allDrivers();
    }

    @GetMapping(value ="/{text}")
    public List<DriverDTO> getDrivers(@PathVariable String text){
        return  driverService.getSearchedDrivers(text);
    }
}
