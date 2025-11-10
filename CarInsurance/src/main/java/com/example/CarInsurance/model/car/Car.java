package com.example.CarInsurance.model.car;

import com.example.CarInsurance.model.proposal.Proposal;

import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonManagedReference;
import lombok.*;

import javax.persistence.*;
import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Entity
public class Car {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private long id;

    @Column(name = "year")
    private int year;

    @Column(name = "is_deleted")
    private boolean isDeleted = false;

    @Column(name = "image")
    private String image;

    @ManyToOne
    @JoinColumn(name = "model_id")
    @JsonBackReference
    private Model model;

    @OneToMany(mappedBy = "car")
    @JsonManagedReference
    private List<Proposal> proposals;
}
