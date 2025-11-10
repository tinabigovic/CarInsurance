package com.example.CarInsurance.repository;

import com.example.CarInsurance.model.car.Brand;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
@Repository
public interface BrandRepository extends JpaRepository<Brand, Long> {
    List<Brand> findByIsDeleted(Boolean isDeleted);
}
