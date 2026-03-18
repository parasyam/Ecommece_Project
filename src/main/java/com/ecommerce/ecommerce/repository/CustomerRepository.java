package com.ecommerce.ecommerce.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.ecommerce.ecommerce.model.Customer;

public interface CustomerRepository extends JpaRepository<Customer, Long> {
	Customer findByName(String name);
}
