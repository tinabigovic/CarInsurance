package com.example.CarInsurance.repository;

import com.example.CarInsurance.model.person.City;
import org.springframework.data.jpa.repository.JpaRepository;

import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface CityRepository extends JpaRepository<City, Long> {

    List<City> findByIsDeleted(Boolean isDeleted);

}
