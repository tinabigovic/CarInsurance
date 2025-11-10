package com.example.CarInsurance.service.interfaces;

import com.example.CarInsurance.model.proposal.Policy;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PolicyRepository extends JpaRepository<Policy,Long> {
}
