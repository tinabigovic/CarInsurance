package com.example.CarInsurance.controller;

import com.example.CarInsurance.converter.dto.CarDTO;

import com.example.CarInsurance.converter.dto.Response;
import com.example.CarInsurance.service.interfaces.CarService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@CrossOrigin(origins = "http://localhost:3000")
@RequestMapping(value = "/cars")
public class CarController {

    @Autowired
    CarService carService;


    @GetMapping
    public ResponseEntity<?> all(@RequestParam Boolean deleted){
        List<CarDTO> list = new ArrayList<>();
        if(deleted){
            System.out.println("true");
            list = carService.allCars();
        }else {
            System.out.println("false");
            list = carService.allCarsIsNotDeleted();
        }
        return new ResponseEntity<>(list, HttpStatus.OK);
    }


    @DeleteMapping(value = "/{id}")
    public ResponseEntity<?> deleteCar(@PathVariable long id){
        carService.deleteCar(id);
        return new ResponseEntity<>("obrisan je auto", HttpStatus.OK );
    }

    @PostMapping(value = "/restoreCar/{id}")
    public  ResponseEntity<?> restoreCar(@PathVariable long id){
        carService.restoreCar(id);
        return new ResponseEntity<>("auto je vracen", HttpStatus.OK );
    }

    @PostMapping
    public ResponseEntity<?> saveCar(@RequestBody CarDTO car){
        carService.saveCar(car);
        return new ResponseEntity<>("car je unet",HttpStatus.OK);
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getCarById(@PathVariable long id){
        CarDTO car = carService.getCardById(id);
        return new ResponseEntity<>(car,HttpStatus.OK);
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> updateCar(@PathVariable long id, @RequestBody CarDTO car){
        CarDTO newCar = carService.updateCar(id,car);
        Response<CarDTO> res = new Response<>("automobil je izmenjen", newCar);
        return  new ResponseEntity<>(res,HttpStatus.OK);
    }


}
