package com.example.CarInsurance.controller;

import com.example.CarInsurance.converter.dto.AddressDTO;
import com.example.CarInsurance.service.interfaces.AddressService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;


public class AddressController {

    @Autowired
    AddressService addressService;

    @GetMapping(value = "/cityId/{cityId}")
    public ResponseEntity<?> getByCity(@PathVariable Long cityId) {
        List<AddressDTO> lista = addressService.getByCityId(cityId);
        return new ResponseEntity<>(addressService.getByCityId(cityId), HttpStatus.OK);
    }

}
