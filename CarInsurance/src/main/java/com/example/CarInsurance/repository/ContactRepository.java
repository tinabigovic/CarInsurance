package com.example.CarInsurance.repository;

import com.example.CarInsurance.model.person.Contact;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ContactRepository extends JpaRepository<Contact, Long> {
}
