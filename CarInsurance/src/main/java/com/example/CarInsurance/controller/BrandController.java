package com.example.CarInsurance.controller;

import com.example.CarInsurance.converter.dto.BrandDTO;
import com.example.CarInsurance.service.interfaces.BrandService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import javax.transaction.Transactional;
import java.util.ArrayList;
import java.util.List;

@Transactional
@RestController
@CrossOrigin(origins = "http://localhost:3000")
@RequestMapping(value = "/brands")
public class BrandController {

    @Autowired
    BrandService brandService;

    @GetMapping
    public ResponseEntity<?> all(@RequestParam Boolean deleted){
        List<BrandDTO> list = new ArrayList<>();
        if(deleted){
            list = brandService.allBrand();
        }else {
            list = brandService.allBrandIsNotDeleted();
        }
        return new ResponseEntity<>(list, HttpStatus.OK);
    }

    @DeleteMapping(value = "/{id}")
    public ResponseEntity<?> deleteBrand(@PathVariable long id){
        brandService.deleteBrand(id);
        return new ResponseEntity<>("obrisan je brend", HttpStatus.OK );
    }
    @PostMapping(value = "/restoreBrand/{id}")
    public  ResponseEntity<?> restoreBrand(@PathVariable long id){
        brandService.restoreBrand(id);
        return new ResponseEntity<>("brend je vracen", HttpStatus.OK );
    }

    @PostMapping
    public ResponseEntity<?> saveBrand(@RequestBody BrandDTO brand){
        brandService.saveBrand(brand);
        return new ResponseEntity<>("brend je unet", HttpStatus.OK );
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> updateBrand(@PathVariable long id, @RequestBody BrandDTO brand){
        brandService.updateBrand(id,brand);
        return  new ResponseEntity<>("brend je izmenjena",HttpStatus.OK);
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getBrandById(@PathVariable long id){
        BrandDTO brand = brandService.getBrandById(id);
        return new ResponseEntity<>(brand,HttpStatus.OK);
    }

}
