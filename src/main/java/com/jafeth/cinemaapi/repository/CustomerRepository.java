package com.jafeth.cinemaapi.repository;

import com.jafeth.cinemaapi.entity.Customer;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CustomerRepository extends JpaRepository<Customer, Long> {
}