package com.example.CarInsurance.repository;

import com.example.CarInsurance.model.payment.CardPayment;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CardPaymentRepository extends JpaRepository<CardPayment,Long> {
}
