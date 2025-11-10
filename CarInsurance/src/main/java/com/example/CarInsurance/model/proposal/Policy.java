package com.example.CarInsurance.model.proposal;

import com.example.CarInsurance.model.payment.Payment;

import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonManagedReference;
import lombok.*;
import javax.persistence.*;
import java.time.LocalDateTime;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Entity
public class Policy {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private long id;

    @Column(name = "date_signed")
    private LocalDateTime dateSigned;

    @Column(name = "money_received_date")
    private LocalDateTime moneyReceivedDate;

    @Column(name = "amount")
    private double amount;

    @Column(name = "is_deleted")
    private boolean isDeleted = false;

    @OneToOne(mappedBy = "policy")
    @JsonBackReference
    private Payment payment;

    @OneToOne(mappedBy = "policy")
    @JsonBackReference
    private Proposal proposal;
}
