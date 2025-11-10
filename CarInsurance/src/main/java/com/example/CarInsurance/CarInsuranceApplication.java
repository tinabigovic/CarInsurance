package com.example.CarInsurance;

import com.example.CarInsurance.model.proposal.Proposal;
import com.example.CarInsurance.repository.ProposalRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class CarInsuranceApplication {

	public static void main(String[] args) {
		SpringApplication.run(CarInsuranceApplication.class, args);
	}

}
