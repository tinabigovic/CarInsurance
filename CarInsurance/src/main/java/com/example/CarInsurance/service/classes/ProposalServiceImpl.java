package com.example.CarInsurance.service.classes;

import com.example.CarInsurance.converter.dto.ProposalDTO;
import com.example.CarInsurance.mapper.car.CarMapper;

import com.example.CarInsurance.converter.dto.SubscriberDTO;
import com.example.CarInsurance.mapper.person.SubscriberMapper;
import com.example.CarInsurance.mapper.proposal.InsurancePlanMapper;

import com.example.CarInsurance.mapper.proposal.ProposalMapper;
import com.example.CarInsurance.model.car.Car;
import com.example.CarInsurance.model.person.*;

import com.example.CarInsurance.model.proposal.Proposal;
import com.example.CarInsurance.model.proposal.ProposalStatus;

import com.example.CarInsurance.model.proposal.*;

import com.example.CarInsurance.repository.*;
import com.example.CarInsurance.service.interfaces.ProposalService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;


import java.time.LocalDateTime;
import java.util.ArrayList;

import java.util.List;

@Service
public class  ProposalServiceImpl implements ProposalService {

    @Autowired
    ProposalRepository proposalRepository;

    @Autowired
    SubscriberRepository subscriberRepository;

    @Autowired
    ProposalMapper proposalMapper;

    @Autowired
    SubscriberRoleRepository subscriberRoleRepository;

    @Autowired
    AddressRepository addressRepository;

    @Autowired
    CarMapper carMapper;

    @Autowired
    CarRepository carRepository;

    @Autowired
    DriverRepository driverRepository;

    @Autowired
    SubscriberMapper subscriberMapper;

    @Autowired
    ContactRepository contactRepository;

    @Autowired
    InsurancePlanMapper insurancePlanMapper;

    @Autowired
    InsurancePlanRepository insurancePlanRepo;

    @Autowired
    InsuranceItemRepository insuranceItemRepo;

    @Autowired
    FranchiseRepository franchiseRepository;

    @Override
    public List<ProposalDTO> allProposals() {
        List<Proposal> lista = proposalRepository.allProposals();
        System.out.println(lista.get(0).getId() + " " + lista.get(0).isValid());
        return proposalMapper.entityToDto(lista);
    }

    @Override
    public void addProposal () {
        Proposal proposal = new Proposal();
//        proba:
        proposal.setLicenceNum("1234");
        proposalRepository.save(proposal);
        System.out.println(proposal.getId());
    }

    @Override
    public ProposalDTO getProposalById(Long id) {
        return proposalMapper.entityToDto(proposalRepository.findById(id).get());
    }

    @Override
    public ProposalDTO getEmptyProposal() {
        Proposal proposal = new Proposal();
        System.out.println("kreiran je prazan proposal");
        proposal.setProposalStatus(ProposalStatus.INITIALIZED);
        proposal.setCreationDate(LocalDateTime.now());
        proposalRepository.save(proposal);
        return proposalMapper.entityToDto(proposal);
    }

    @Override
    public ProposalDTO setSubscriber(Long idProposal, Long idSubscriber) {
        Proposal proposal = proposalRepository.findById(idProposal).get();
        Subscriber subscriber = subscriberRepository.findById(idSubscriber).get();
        proposal.setSubscriber(subscriber);
        proposal.setProposalStatus(ProposalStatus.SUBSCRIBER_ADDED);
        proposalRepository.save(proposal);
        return proposalMapper.entityToDto(proposal);
    }

    @Override
    public ProposalDTO setNewSubscriber(SubscriberDTO subscriberDTO, Long proposalId) {
        Subscriber subscriber = subscriberMapper.dtoToEntity(subscriberDTO);
        Contact contact = subscriber.getContact();
        contactRepository.save(contact);
        subscriberRepository.save(subscriber);
        Proposal proposal = proposalRepository.findById(proposalId).get();
        proposal.setSubscriber(subscriber);
        proposalRepository.save(proposal);
        return proposalMapper.entityToDto(proposal);
    }

    @Override
    public ProposalDTO setCar(Long proposalId, String licenceNum, Long carId) {
        Proposal proposal = proposalRepository.findById(proposalId).get();
        proposal.setLicenceNum(licenceNum);
        Car car = carRepository.findById(carId).get();
        proposal.setCar(car);
        proposalRepository.save(proposal);
        return proposalMapper.entityToDto(proposal);
    }

    @Override
    public ProposalDTO setDrivers(Long proposalId,List<Long> driversId) {

        List<Driver>drivers = new ArrayList<Driver>();
        Proposal proposal = proposalRepository.findById(proposalId).get();
        for (Long driverId : driversId) {
            Driver d= driverRepository.findById(driverId).get();
            drivers.add(d);
            d.getProposals().add(proposal);
            driverRepository.save(d);

        }
        proposal.setDrivers(drivers);
        proposalRepository.save(proposal);
        return proposalMapper.entityToDto(proposal);
    }
    public ProposalDTO setInsurancePlan(String percentage,Long planId, Long itemId, Long proposalId) {
        Proposal proposal = proposalRepository.findById(proposalId).get();
        InsurancePlan plan = insurancePlanRepo.findById(planId).get();
//        ako je specificiran item, onda napravi specificnu fransizu
        if (itemId != 0) {
            int percent = Integer.parseInt(percentage);
            InsuranceItem item = insuranceItemRepo.findById(itemId).get();
            Franchise franchise = new Franchise();
            franchise.setProposal(proposal);
            franchise.setInsuranceItem(item);
            franchise.setDeleted(false);
            franchise.setPercentage(percent);
            franchiseRepository.save(franchise);
        }
        proposal.setInsurancePlan(plan);
        proposal.calculateAmount();
        proposalRepository.save(proposal);
        return proposalMapper.entityToDto(proposal);
    }

}
