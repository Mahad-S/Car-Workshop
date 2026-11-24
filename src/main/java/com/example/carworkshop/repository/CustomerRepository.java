package com.example.carworkshop.repository;

import com.example.carworkshop.entity.Customer;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.Optional;
import java.util.List;

public interface CustomerRepository
        extends JpaRepository<Customer, Long> {

    Optional<Customer> findByName(String name);

    @Query("SELECT DISTINCT c FROM Customer c LEFT JOIN FETCH c.vehicles")
    List<Customer> findAllCustomersWithVehicles();
}