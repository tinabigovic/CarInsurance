package com.example.CarInsurance.model.proposal;

import com.fasterxml.jackson.annotation.JsonManagedReference;
import lombok.*;

import javax.persistence.*;
import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Entity
public class InsurancePlan {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private long id;

    @Column(name = "name")
    private String name;

    @Column(name = "is_premium")
    private boolean isPremium;

    @Column(name = "is_deleted")
    private boolean isDeleted = false;

    @OneToMany(mappedBy = "insurancePlan")
    @JsonManagedReference
    private List<Proposal> proposals;

    @ManyToMany(mappedBy = "insurancePlans")
    private List<InsuranceItem> insuranceItems;
}
