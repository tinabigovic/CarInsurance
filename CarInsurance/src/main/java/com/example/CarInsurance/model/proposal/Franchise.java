package com.example.CarInsurance.model.proposal;


import com.fasterxml.jackson.annotation.JsonBackReference;
import lombok.*;

import javax.persistence.*;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Entity
public class Franchise {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private long id;

    @Column(name = "percentage")
    private int percentage;

    @Column(name = "is_deleted")
    private boolean isDeleted = false;

    @ManyToOne
    @JoinColumn(name = "proposal_id")
    @JsonBackReference
    private Proposal proposal;

    @ManyToOne
    @JoinColumn(name = "insurance_item_id")
    @JsonBackReference
    private InsuranceItem insuranceItem;
}
