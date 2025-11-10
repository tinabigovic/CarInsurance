package com.example.CarInsurance.controller;

import com.example.CarInsurance.converter.dto.CityDTO;
import com.example.CarInsurance.converter.dto.ZipDTO;
import com.example.CarInsurance.service.interfaces.CityService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;


import java.util.ArrayList;
import java.util.List;


@RestController
@CrossOrigin(origins = "http://localhost:3000")
@RequestMapping(value = "/cities")
public class CityController {

    @Autowired
    CityService cityService;

    @GetMapping
    public ResponseEntity<List<CityDTO>> all(@RequestParam Boolean deleted){
        List<CityDTO> list = new ArrayList<>();
        if(deleted){
            list = cityService.allCities();
        }else{
            list = cityService.allCitiesIsNotDeleted();
        }
        return new ResponseEntity<>(list, HttpStatus.OK);
    }
    @DeleteMapping(value ="/{id}")
    public ResponseEntity<?> deleteCity(@PathVariable long id){
        cityService.deleteCity(id);
        return new ResponseEntity<>("grad je obrisana", HttpStatus.OK);
    }

    @DeleteMapping(value ="/restoreCity/{id}")
    public ResponseEntity<?> restoreCity(@PathVariable long id){
        cityService.restoreCity(id);
        return new ResponseEntity<>("grad je vracena", HttpStatus.OK);
    }

    @PostMapping
    public ResponseEntity<?> saveCity(@RequestBody CityDTO city){
        cityService.saveCity(city);
        return new ResponseEntity<>("grad je unet",HttpStatus.OK);
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getCityById(@PathVariable long id){
        CityDTO city = cityService.getCityById(id);
        return new ResponseEntity<>(city,HttpStatus.OK);
    }
    @PutMapping("/{id}")
    public ResponseEntity<?> updateCity(@PathVariable long id, @RequestBody CityDTO city){
        cityService.updateCity(id,city);
        return  new ResponseEntity<>("gard je izmenjen",HttpStatus.OK);
    }

    @GetMapping("/getZips/{id}")
    public ResponseEntity<?> getZipsByCity (@PathVariable long id){
        List<ZipDTO> zips = cityService.getZipsByCity(id);
        return new ResponseEntity<>(zips,HttpStatus.OK);
    }

    @PostMapping("/setCountry/{id}")
    public ResponseEntity<?> setCountry (@PathVariable long id,@RequestBody CityDTO city){
        CityDTO newCity = cityService.setCountry(id,city);
        return new ResponseEntity<>(newCity,HttpStatus.OK);

    }
}
