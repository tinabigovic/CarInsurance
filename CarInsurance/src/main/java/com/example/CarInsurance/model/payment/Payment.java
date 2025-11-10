package com.example.CarInsurance.model.payment;


import com.example.CarInsurance.model.proposal.Policy;
import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonManagedReference;
import lombok.*;

import javax.persistence.*;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Entity

public class Payment {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private long id;

    @Column(name = "is_deleted")
    private boolean isDeleted = false;

    @OneToOne(mappedBy = "payment")
    private ChequePayment chequePayment;

    @OneToOne(mappedBy = "payment")
    @JsonBackReference
    private CardPayment cardPayment;

    @OneToOne(mappedBy = "payment")
    @JsonBackReference
    private BankPayment bankPayment;

    @ManyToOne
    @JoinColumn(name = "payment_mode_id")
    @JsonBackReference
    private PaymentMode paymentMode;

    @OneToOne
    @JoinColumn(name = "policy_id")
    @JsonManagedReference
    private Policy policy;

    public Object getPayment() {
        switch (paymentMode.getName().toLowerCase()){
            case "cheque":
                return chequePayment;
            case "card":
                return cardPayment;
            case "bank":
                return bankPayment;
            default:
                return null;
        }
    }
}
