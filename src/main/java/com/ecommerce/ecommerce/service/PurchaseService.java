package com.ecommerce.ecommerce.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.ecommerce.ecommerce.model.Purchase;
import com.ecommerce.ecommerce.repository.PurchaseRepository;

@Service

public class PurchaseService {
	private PurchaseRepository purchaseRepo;

	public PurchaseService(PurchaseRepository purchaseRepo) {
		this.purchaseRepo = purchaseRepo;
	}

	public List<Purchase> getAllPurchases() {
		return purchaseRepo.findAll();
	}

}
