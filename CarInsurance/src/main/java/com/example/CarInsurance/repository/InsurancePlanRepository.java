package com.example.CarInsurance.repository;

import com.example.CarInsurance.model.proposal.InsurancePlan;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface InsurancePlanRepository extends JpaRepository<InsurancePlan, Long> {

    @Query("select i from InsurancePlan i where i.isPremium=false")
    public List<InsurancePlan> basicPlans();
    @Query("select i from InsurancePlan i where i.isPremium=true")
    public List<InsurancePlan> premiumPlans();
}
