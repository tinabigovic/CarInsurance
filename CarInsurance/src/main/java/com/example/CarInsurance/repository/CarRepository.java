package com.example.CarInsurance.repository;

import com.example.CarInsurance.model.car.Car;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface CarRepository extends JpaRepository<Car,Long> {

//    Car findCarById(long id);
    List<Car> findByIsDeleted(Boolean isDeleted);

}
