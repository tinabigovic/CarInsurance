package com.example.CarInsurance.repository;

import com.example.CarInsurance.model.person.Zip;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ZipRepository extends JpaRepository<Zip, Long> {
}
