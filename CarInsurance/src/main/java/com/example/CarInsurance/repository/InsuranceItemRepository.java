package com.example.CarInsurance.repository;

import com.example.CarInsurance.model.proposal.InsuranceItem;
import org.springframework.data.jpa.repository.JpaRepository;

public interface InsuranceItemRepository extends JpaRepository<InsuranceItem, Long> {
}
