package com.example.CarInsurance.model.person;

import com.example.CarInsurance.model.proposal.Proposal;
import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonManagedReference;
import lombok.*;

import javax.persistence.*;
import java.util.List;

@Data
@Getter
@Setter
@ToString
@AllArgsConstructor
@Entity
public class Subscriber extends Person {

    public Subscriber() {super();}

    @ManyToOne
    @JoinColumn(name = "subscriber_role_id")
    @JsonBackReference
    private SubscriberRole subscriberRole;

    @OneToMany(mappedBy = "subscriber")
    @JsonManagedReference
    private List<Proposal> proposals;

    @OneToOne
    @JoinColumn(name = "contact_id")
    @JsonManagedReference
    private Contact contact;

    @ManyToOne
    @JoinColumn(name = "address_id")
    @JsonBackReference
    private Address address;
}

