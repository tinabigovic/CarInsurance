package com.example.CarInsurance.controller;


import com.example.CarInsurance.converter.dto.CityDTO;
import com.example.CarInsurance.converter.dto.CountryDTO;

import com.example.CarInsurance.service.interfaces.CountryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.ArrayList;
import java.util.List;




@RestController
@CrossOrigin(origins = "http://localhost:3000")
@RequestMapping(value = "/country")
public class CountryController {

    @Autowired
    CountryService countryService;

    @GetMapping
    public ResponseEntity<List<CountryDTO>> all(@RequestParam Boolean deleted){
        List<CountryDTO> list = new ArrayList<>();
        if(deleted){
            list = countryService.allCountry();
        }else{
            list = countryService.allCountryIsNotDeleted();
        }
        return new ResponseEntity<>(list, HttpStatus.OK);
    }

    @DeleteMapping(value ="/{id}")
    public ResponseEntity<?> deleteCountry(@PathVariable long id){
        countryService.deleteCountry(id);
        return new ResponseEntity<>("drzava je obrisana", HttpStatus.OK);
    }

    @DeleteMapping(value ="/restoreCountry/{id}")
    public ResponseEntity<?> restoreCountry(@PathVariable long id){
        countryService.restoreCountry(id);
        return new ResponseEntity<>("drzava je vracena", HttpStatus.OK);
    }

    @PostMapping
    public ResponseEntity<?> saveCountry(@RequestBody CountryDTO country){
        countryService.saveCountry(country);
        return new ResponseEntity<>("zemlja je unet", HttpStatus.OK );
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> updateCountry(@PathVariable long id, @RequestBody CountryDTO country){
        countryService.updateCountry(id,country);
        return  new ResponseEntity<>("zemlja je izmenjena",HttpStatus.OK);
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getCountryById(@PathVariable long id){
        if(id==0){
            System.out.println("usao kod get contry");
        }

        CountryDTO country = countryService.getCountryById(id);
        return new ResponseEntity<>(country,HttpStatus.OK);
    }

    @GetMapping("/getCities/{id}")
    public ResponseEntity<?> getCitiesByCountry (@PathVariable long id){
        List<CityDTO> cities = countryService.getCitiesByCountry(id);
        return new ResponseEntity<>(cities,HttpStatus.OK);
    }

}
