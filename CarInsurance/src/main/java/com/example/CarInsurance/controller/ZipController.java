package com.example.CarInsurance.controller;

import com.example.CarInsurance.converter.dto.ZipDTO;
import com.example.CarInsurance.service.interfaces.ZipService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import javax.transaction.Transactional;

@Transactional
@RestController
@CrossOrigin(origins = "http://localhost:3000")
@RequestMapping(value = "/zips")
public class ZipController {

    @Autowired
    ZipService zipService;

    @GetMapping("/getZip/{id}")
    public ResponseEntity<?> getZipById(@PathVariable long id){
        ZipDTO zip = zipService.getZipById(id);
        return new ResponseEntity<>(zip, HttpStatus.OK);
    }
}
