package com.ecommerce.ecommerce.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.ecommerce.ecommerce.model.Purchase;

public interface PurchaseRepository extends JpaRepository<Purchase, Long> {

}
