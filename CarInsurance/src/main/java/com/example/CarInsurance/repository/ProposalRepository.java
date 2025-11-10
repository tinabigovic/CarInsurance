package com.example.CarInsurance.repository;

import com.example.CarInsurance.model.proposal.Proposal;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ProposalRepository extends JpaRepository<Proposal, Long>{

    @Query("SELECT p from Proposal p")
    List<Proposal> allProposals();

}
