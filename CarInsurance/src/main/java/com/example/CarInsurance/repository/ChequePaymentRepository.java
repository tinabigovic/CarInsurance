package com.example.CarInsurance.repository;

import com.example.CarInsurance.model.payment.ChequePayment;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ChequePaymentRepository extends JpaRepository<ChequePayment,Long> {
}
