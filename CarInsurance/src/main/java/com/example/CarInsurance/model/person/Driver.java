package com.example.CarInsurance.model.person;

import com.example.CarInsurance.model.proposal.Proposal;
import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonManagedReference;
import lombok.*;

import javax.persistence.*;
import java.time.LocalDateTime;
import java.util.List;

@Data
@AllArgsConstructor
@Entity
public class Driver extends Person{

    public Driver() {super();}

    @Column(name = "licence_num")
    private String licenceNum;

    @Column(name="licence_obtained")
    private LocalDateTime licenceObtained;

    @Column(name="years_insured")
    private int yearsInsured;

    @ManyToMany
    @JoinTable(
            name = "driver_proposal",
            joinColumns = @JoinColumn(name="driver_id"),
            inverseJoinColumns = @JoinColumn(name="proposal_id")
    )
    @JsonBackReference
    private List<Proposal>proposals;

    @ManyToMany
    @JoinTable(
            name = "driver_risk",
            joinColumns = @JoinColumn(name="driver_id"),
            inverseJoinColumns = @JoinColumn(name="risk_id")
    )
    @JsonBackReference
    private List<Risk>risks;

    @OneToMany(mappedBy = "driver")
    @JsonManagedReference
    private List<AccidentHistory> accidentHistories;

    @OneToOne
    @JoinColumn(name = "contact_id")
    @JsonManagedReference
    private Contact contact;

    @ManyToOne
    @JoinColumn(name = "address_id")
    @JsonBackReference
    private Address address;
}
