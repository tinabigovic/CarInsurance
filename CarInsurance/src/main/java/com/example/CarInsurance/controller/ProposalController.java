package com.example.CarInsurance.controller;

import com.example.CarInsurance.converter.dto.ProposalDTO;
import com.example.CarInsurance.converter.dto.SubscriberDTO;
import com.example.CarInsurance.service.interfaces.ProposalService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@RestController
@RequestMapping(value = "/proposals")
@CrossOrigin(origins = "http://localhost:3000")
public class ProposalController {

    @Autowired
    ProposalService proposalService;

    @GetMapping
    public ResponseEntity<List<ProposalDTO>> all() {
        return new ResponseEntity<>(proposalService.allProposals(), HttpStatus.OK);
    }

    @PostMapping
    public ResponseEntity<ProposalDTO> create() {
        return new ResponseEntity<>(proposalService.getEmptyProposal(), HttpStatus.OK);
    }

    @GetMapping(value = "/{id}")
    ResponseEntity<ProposalDTO> getById(@PathVariable("id") Long id) {
        return new ResponseEntity<>(proposalService.getProposalById(id), HttpStatus.OK);
    }

    //    setovanje elemenata proposala:
//    setovanje postojeceg subscribera:
    @PutMapping
    public ProposalDTO setSubscriber(@RequestParam("idProposal") Long idProposal, @RequestParam("idSubscriber") Long idSubscriber) {
        return proposalService.setSubscriber(idProposal, idSubscriber);
    }

    @PutMapping(value = "/subscriber")
    public ResponseEntity<?> setNewSubscriber(@RequestParam("idProposal") Long idProposal, @RequestBody SubscriberDTO subscriberDTO) {
        return new ResponseEntity<>(proposalService.setNewSubscriber(subscriberDTO, idProposal), HttpStatus.OK);
    }

    @PutMapping(value = "/car")
    public ResponseEntity<?> setCar (@RequestParam("proposalId") Long proposalId, @RequestParam("licenceNum") String licenceNum, @RequestParam ("carId")Long carId){
        return new ResponseEntity<>(proposalService.setCar(proposalId,licenceNum,carId),HttpStatus.OK);
    }

    @PutMapping(value = "/drivers")
    public ResponseEntity<?> addDrivers (@RequestParam("proposalId") Long proposalId,@RequestBody List<Long> selectDrivers){
        return new ResponseEntity<>(proposalService.setDrivers(proposalId,selectDrivers),HttpStatus.OK);
    }


    @PutMapping(value = "/franchise")
    public ResponseEntity<?> setFranchiseToItem(@RequestParam("percentage") String percentage,
                                                @RequestParam("planId") Long planId,
                                                @RequestParam("itemId") Long itemId,
                                                @RequestParam("proposalId") Long proposalId) {
        System.out.println("proposalid je " + proposalId);
        return new ResponseEntity<>(proposalService.setInsurancePlan(percentage, planId, itemId, proposalId), HttpStatus.OK);
    }
}
