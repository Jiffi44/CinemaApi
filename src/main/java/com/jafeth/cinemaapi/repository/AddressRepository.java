package com.jafeth.cinemaapi.repository;

import com.jafeth.cinemaapi.entity.Address;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

// Repository för Address-entity med CRUD via JpaRepository
public interface AddressRepository extends JpaRepository<Address, Long> {
    List<Address> findByCustomerId(Long customerId);
}