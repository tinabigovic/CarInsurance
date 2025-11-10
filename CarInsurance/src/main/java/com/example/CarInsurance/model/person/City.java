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
public class City {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private long id;

    @Column(name = "name")
    private String name;

    @Column(name = "is_deleted")
    private boolean isDeleted = false;

    @OneToMany(mappedBy = "city")
    @JsonManagedReference
    private List<Address> addresses;

    @OneToMany(mappedBy = "city")
    private List<Zip> zips;

    @ManyToOne
    @JoinColumn(name = "country_id")
    private Country country;
}
