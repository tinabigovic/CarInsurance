package com.example.CarInsurance.controller;

import com.example.CarInsurance.converter.dto.CarDTO;
import com.example.CarInsurance.converter.dto.ModelDTO;
import com.example.CarInsurance.service.interfaces.ModelService;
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
@RequestMapping(value = "/models")
public class ModelController {

    @Autowired
    ModelService modelService;

    @GetMapping
    public ResponseEntity<?> all(@RequestParam Boolean deleted){
        List<ModelDTO> list = new ArrayList<>();
        if(deleted){
            list = modelService.allModel();
        }else{
            list = modelService.allModelIsNotDeleted();
        }
        return new ResponseEntity<>(list, HttpStatus.OK);
    }

    @DeleteMapping(value = "/{id}")
    public ResponseEntity<?> deleteModel(@PathVariable long id){
        modelService.deleteModel(id);
        return new ResponseEntity<>("obrisan je auto", HttpStatus.OK );
    }

    @PostMapping(value = "/restoreModel/{id}")
    public  ResponseEntity<?> restoreModel(@PathVariable long id){
        modelService.restoreModel(id);
        return new ResponseEntity<>("auto je vracen", HttpStatus.OK );
    }

    @PostMapping
    public ResponseEntity<?> saveModel(@RequestBody ModelDTO model){
        modelService.saveModel(model);
        return new ResponseEntity<>("model je unet",HttpStatus.OK);
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getModelById(@PathVariable long id){
        ModelDTO model = modelService.getModelById(id);
        return new ResponseEntity<>(model,HttpStatus.OK);
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> updateModel(@PathVariable long id, @RequestBody ModelDTO model){
        modelService.updateModel(id,model);
        return  new ResponseEntity<>("model je izmenjen",HttpStatus.OK);
    }

    @PostMapping("/setBrand/{id}")
    public ResponseEntity<?> setBrand (@PathVariable long id, @RequestBody ModelDTO model){
        ModelDTO newModel = modelService.setBrand(id,model);
        return new ResponseEntity<>(newModel,HttpStatus.OK);
    }

    @GetMapping ("/getModelsByBrand/{id}")
    public ResponseEntity<?> getModelsByBrand (@PathVariable long id){
        List<ModelDTO> models = modelService.getModelByBrand(id);
        return new ResponseEntity<>(models,HttpStatus.OK);
    }

    @GetMapping("/getCars/{id}")
    public ResponseEntity<?> getCarsByModel (@PathVariable long id){
        List<CarDTO> cars = modelService.getCars(id);
        return new ResponseEntity<>(cars,HttpStatus.OK);
    }
}
