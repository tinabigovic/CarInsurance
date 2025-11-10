package com.example.CarInsurance.repository;

import com.example.CarInsurance.model.person.Country;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;


import java.util.List;

@Repository
public interface CountryRepository extends JpaRepository<Country, Long> {

    List<Country> findByIsDeleted(Boolean isDeleted);

}
