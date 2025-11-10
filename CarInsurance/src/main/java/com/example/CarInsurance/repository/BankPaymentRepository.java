package com.example.CarInsurance.repository;

import com.example.CarInsurance.model.payment.BankPayment;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface BankPaymentRepository extends JpaRepository<BankPayment,Long> {

}
