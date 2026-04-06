package com.ecommerce.ecommerce.controller;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.ecommerce.ecommerce.model.Purchase;
import com.ecommerce.ecommerce.service.PurchaseService;

@RestController
@RequestMapping("/purchase")
public class PurchaseController {
	private PurchaseService purchaseService;

	public PurchaseController(PurchaseService purchaseService) {
		this.purchaseService = purchaseService;
	}

	@GetMapping
	public List<Purchase> getAll() {
		return purchaseService.getAllPurchases();
	}

}
