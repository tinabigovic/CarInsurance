package com.example.CarInsurance.repository;

import com.example.CarInsurance.model.person.Address;
import org.springframework.data.jpa.repository.JpaRepository;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface AddressRepository extends JpaRepository<Address, Long> {
    List<Address> findByIsDeleted(Boolean isDeleted);

    @Query("select a from Address a where a.city.id=:idCity")
    public List<Address> getByCityId(@Param("idCity") Long idCity);

}
