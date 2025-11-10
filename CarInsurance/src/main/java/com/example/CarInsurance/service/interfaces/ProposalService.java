package com.example.CarInsurance.service.interfaces;



import com.example.CarInsurance.converter.dto.ProposalDTO;
import com.example.CarInsurance.converter.dto.SubscriberDTO;

import java.util.List;


public interface ProposalService {

    public List<ProposalDTO> allProposals();
    public void addProposal();
    public ProposalDTO getProposalById(Long id);
    public ProposalDTO getEmptyProposal();
    public ProposalDTO setSubscriber(Long idProposal, Long idSubscriber);
    public ProposalDTO setCar(Long proposalId, String licenceNum, Long carId);
    public ProposalDTO setDrivers(Long proposalId,List<Long>driversId);
    public ProposalDTO setNewSubscriber(SubscriberDTO subscriberDTO, Long proposalId);
    public ProposalDTO setInsurancePlan(String percentage, Long itemId, Long planId, Long proposalId);
}
