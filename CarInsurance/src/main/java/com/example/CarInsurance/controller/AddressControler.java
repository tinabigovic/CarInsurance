package com.example.CarInsurance.controller;

import com.example.CarInsurance.converter.dto.AddressDTO;
import com.example.CarInsurance.service.interfaces.AddressService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@CrossOrigin(origins = "http://localhost:3000")
@RequestMapping(value = "/addresses")
public class AddressControler {

    @Autowired
    AddressService addressService;

    @GetMapping
    public ResponseEntity<?> all(@RequestParam Boolean deleted){
        List<AddressDTO> list = new ArrayList<>();
        if(deleted){
            System.out.println("true");
            list = addressService.allAdresses();
        }else {
            System.out.println("false");
            list = addressService.allAdressesIsNotDeleted();
        }

        return new ResponseEntity<>(list, HttpStatus.OK);
    }
    @DeleteMapping(value = "/{id}")
    public ResponseEntity<?> deleteAddress(@PathVariable long id){
        addressService.deleteAddress(id);
        return new ResponseEntity<>("obrisana je adresa", HttpStatus.OK );
    }

    @PostMapping(value = "/restoreAddress/{id}")
    public  ResponseEntity<?> restoreAddress(@PathVariable long id){
        addressService.restoreAddress(id);
        return new ResponseEntity<>("adresa je vracena", HttpStatus.OK );
    }

    @PostMapping
    public ResponseEntity<?> saveAddress(@RequestBody AddressDTO address){
        addressService.saveAddress(address);
        return  new ResponseEntity<>("adresa je uneta", HttpStatus.OK);
    }

    @GetMapping(value = "/{id}")
    public ResponseEntity<?> getAddressById(@PathVariable long id){
        AddressDTO address = addressService.getAddressById(id);
        return new ResponseEntity<>(address, HttpStatus.OK);
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> updateAddress(@PathVariable long id, @RequestBody AddressDTO address){
        addressService.updateAddress(id,address);
        return new ResponseEntity<>("Adresa je izmenejna", HttpStatus.OK);
    }

    @GetMapping(value = "/cityId/{cityId}")
    public ResponseEntity<?> getByCity(@PathVariable Long cityId) {
        List<AddressDTO> lista = addressService.getByCityId(cityId);
        return new ResponseEntity<>(addressService.getByCityId(cityId), HttpStatus.OK);
    }
}
