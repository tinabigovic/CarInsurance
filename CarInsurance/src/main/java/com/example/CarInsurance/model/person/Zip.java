package com.example.CarInsurance.model.person;

import com.fasterxml.jackson.annotation.JsonManagedReference;
import lombok.*;

import javax.persistence.*;
import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Entity
public class Zip {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private long id;

    @Column(name = "zip_number")
    private int zipNumber;

    @Column(name = "is_deleted")
    private boolean isDeleted = false;

    @OneToMany(mappedBy = "zip")
    @JsonManagedReference
    private List<Address> addresses;

    @ManyToOne
    @JoinColumn(name = "city_id")
    private City city;

}
