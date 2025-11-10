package com.example.CarInsurance.mapper.proposal;

import com.example.CarInsurance.converter.dto.ProposalDTO;
import com.example.CarInsurance.mapper.BaseMapper;
import com.example.CarInsurance.model.proposal.Proposal;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

@Component
public class ProposalMapper implements BaseMapper<Proposal, ProposalDTO> {

    @Autowired
    PolicyMapper policyMapper;

    @Override
    public Proposal dtoToEntity(ProposalDTO proposalDto) {
        if (proposalDto == null) {
            return  null;
        }

        Proposal proposal = new Proposal();
        proposal.setId(proposalDto.getId());
        if (proposalDto.getIsValid().equals("true")) {
            proposal.setValid(true);
        } else {
            proposal.setValid(false);
        }
        if (proposalDto.getCreationDate() != null) {
            DateTimeFormatter dtf = DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm");
            proposal.setCreationDate(LocalDateTime.parse(proposalDto.getCreationDate(), dtf));
        }
        proposal.setAmount(proposalDto.getAmount());
        proposal.setLicenceNum(proposalDto.getLicenceNum());
        proposal.setProposalStatus(proposalDto.getProposalStatus());

        return  proposal;
    }

    @Override
    public ProposalDTO entityToDto(Proposal proposal) {

        if (proposal == null) {
            return null;
        }

        ProposalDTO proposalDTO = new ProposalDTO();
        proposalDTO.setId(proposal.getId());
        if (proposal.isValid()) {
            proposalDTO.setIsValid("true");
        } else {
            proposalDTO.setIsValid("false");
        }
        if (proposal.getCreationDate() != null) {
            DateTimeFormatter dtf = DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm");
            proposalDTO.setCreationDate(proposal.getCreationDate().format(dtf));
        }
        proposalDTO.setAmount(proposal.getAmount());
        proposalDTO.setLicenceNum(proposal.getLicenceNum());
        proposalDTO.setProposalStatus(proposal.getProposalStatus());

        return proposalDTO;
    }
}
