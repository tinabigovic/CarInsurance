package com.example.CarInsurance.controller;

import com.example.CarInsurance.service.interfaces.SubscriberRoleService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@CrossOrigin(origins = "http://localhost:3000")
@RequestMapping(value = "/subscriberRole")
public class SubscriberRoleController {

    @Autowired
    SubscriberRoleService subscriberRoleService;

    @GetMapping
    public ResponseEntity<?> all() {
        return new ResponseEntity<>(subscriberRoleService.all(), HttpStatus.OK);
    }
}
