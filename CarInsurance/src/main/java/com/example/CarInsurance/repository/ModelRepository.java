package com.example.CarInsurance.repository;

import com.example.CarInsurance.model.car.Model;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ModelRepository extends JpaRepository<Model,Long> {
    List<Model> findByIsDeleted(Boolean isDeleted);
    public Model findByName(String name);
}
