package com.example.CarInsurance.repository;

import com.example.CarInsurance.model.person.SubscriberRole;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface SubscriberRoleRepository extends JpaRepository<SubscriberRole, Long> {
}
