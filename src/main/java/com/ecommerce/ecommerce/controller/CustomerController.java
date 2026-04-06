package com.ecommerce.ecommerce.controller;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.ecommerce.ecommerce.model.Customer;
import com.ecommerce.ecommerce.service.CustomerService;

@RestController
@RequestMapping("/customers")
public class CustomerController {
	private CustomerService service;

	public CustomerController(CustomerService service) {
		this.service = service;
	}

	@PostMapping
	public Customer add(@RequestBody Customer c) {
		return service.addCustomer(c);
	}

	@GetMapping
	public List<Customer> getAll() {
		return service.getAllCustomers();
	}

	@PostMapping("/buy")
	public String buy(@RequestParam String customerName, @RequestParam String productName, @RequestParam int quantity) {

		return service.buyProduct(customerName, productName, quantity);
	}

}
