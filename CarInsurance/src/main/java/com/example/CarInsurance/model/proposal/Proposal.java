package com.example.CarInsurance.model.proposal;

import com.example.CarInsurance.converter.ProposalStatusConverter;
import com.example.CarInsurance.model.car.Car;
import com.example.CarInsurance.model.person.Driver;
import com.example.CarInsurance.model.person.Subscriber;
import com.example.CarInsurance.model.person.AccidentHistory;

import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonManagedReference;
import lombok.*;

import javax.persistence.*;
import java.time.LocalDateTime;
import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Entity
public class Proposal {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private long id;

    @Column(name = "is_valid")
    private boolean isValid;

    @Column(name = "creation_date")
    private LocalDateTime creationDate;

    @Column(name = "amount")
    private double amount;

    @Column(name = "licence_num")
    private String licenceNum;

    @Column(name = "is_deleted")
    private boolean isDeleted = false;

    @Convert(converter = ProposalStatusConverter.class)
    private ProposalStatus proposalStatus;

    @OneToOne
    @JoinColumn(name = "policy_id")
    @JsonManagedReference
    private Policy policy;

    @ManyToOne
    @JoinColumn(name = "insurance_plan_id")
    @JsonBackReference
    private InsurancePlan insurancePlan;

    @OneToMany(mappedBy = "proposal")
    @JsonManagedReference
    private List<Franchise> franchises;

    @ManyToOne
    @JoinColumn(name = "car_id")
    @JsonBackReference
    private Car car;

    @ManyToMany(mappedBy = "proposals")
    @JsonManagedReference
    private List<Driver> drivers;

    @ManyToOne
    @JoinColumn(name = "subscriber_id")
    @JsonBackReference
    private Subscriber subscriber;

    public void calculateAmount () {
        double amount = 0;
        for (Franchise franchise : franchises) {
            amount += franchise.getInsuranceItem().getAmount() * ((double) franchise.getPercentage() / 100);
            System.out.println(franchise.getInsuranceItem().getAmount() + " am fr");
        }
        int riskCount = 0;
        for (Driver driver : drivers) {
        int responsibleAccidents = (int) driver.getAccidentHistories().stream().filter(AccidentHistory::isWasResponsible).count () ;
        amount *= Math.pow(1.4, responsibleAccidents);
        riskCount += driver.getRisks().size();
        }
        amount *= Math.pow (1.05, riskCount);
        this.amount = amount;
    }
}
