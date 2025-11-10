package com.example.CarInsurance.controller;

import com.example.CarInsurance.converter.dto.SubscriberDTO;
import com.example.CarInsurance.model.person.Gender;
import com.example.CarInsurance.model.person.MaritalStatus;
import com.example.CarInsurance.service.interfaces.SubscriberService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Arrays;
import java.util.List;

@RestController
@CrossOrigin(origins = "http://localhost:3000")
@RequestMapping(value = "/subscribers")
public class SubscriberController{

    @Autowired
    SubscriberService subscriberService;

    @GetMapping()
    public List<SubscriberDTO> all() {
        return subscriberService.allSubscribers();
    }

    @PostMapping
    public ResponseEntity<?> create() {
        return new ResponseEntity<>(subscriberService.createSubscriber(), HttpStatus.OK);
    };

//    vrati listu gendera
    @GetMapping(value = "/genders")
    public List<Gender> genders() {
        List<Gender> genders = Arrays.asList(Gender.values());
        return genders;
    }
//    vrati listu marital statusa
    @GetMapping(value = "/maritalStatuses")
    public List<MaritalStatus> maritalStatuses() {
        List<MaritalStatus> maritalStatuses = Arrays.asList(MaritalStatus.values());
        return maritalStatuses;
    }

//    setuj adresu subscriberu
    @PutMapping()
    public ResponseEntity<?> setAddressForSubscriber(@RequestParam("subscriberId") Long subscriberId, @RequestParam("addressId") Long addressId) {
        return new ResponseEntity<>(subscriberService.setAddressForSubscriber(subscriberId, addressId), HttpStatus.OK);
    }

//    @GetMapping(value = "search")
//    public ResponseEntity<?> getSearchedSubscribers(@RequestParam("find") String find) {
//        return new ResponseEntity<>(subscriberService.getSearchedSubscribers(find), HttpStatus.OK);
//    }

//    metod koji vraca subscribere pretrazene po jmgu == VRATICU AKO POPRAVIM AXIOS CATCH
    @GetMapping(value = "search")
    public ResponseEntity<?> getSearchedSubscribers(@RequestParam("find") String find) {
        if (!subscriberService.getSearchedSubscribers(find).isEmpty()) {
            return new ResponseEntity<>(subscriberService.getSearchedSubscribers(find), HttpStatus.OK);
        } else {
            return new ResponseEntity<>(subscriberService.getSearchedSubscribers(find), HttpStatus.NOT_FOUND);
        }
    }

}
