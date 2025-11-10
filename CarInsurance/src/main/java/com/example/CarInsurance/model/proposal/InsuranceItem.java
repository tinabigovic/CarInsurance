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
public class InsuranceItem {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private long id;

    @Column(name = "name")
    private String name;

    @Column(name = "is_optional")
    private boolean isOptional;

    @Column(name = "franchise_percentage")
    private int franchisePercentage;

    @Column(name = "amount")
    private double amount;

    @Column(name = "is_deleted")
    private boolean isDeleted = false;

    @OneToMany(mappedBy = "insuranceItem")
    @JsonManagedReference
    private List<Franchise> franchises;

    @ManyToMany
    @JoinTable(
            name = "insuranceItem_insurancePlan",
            joinColumns = @JoinColumn(name = "insurance_item_id"),
            inverseJoinColumns = @JoinColumn(name = "insurance_plan_id")
    )
    private List<InsurancePlan> insurancePlans;
}
