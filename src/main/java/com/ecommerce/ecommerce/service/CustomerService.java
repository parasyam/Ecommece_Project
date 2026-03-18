package com.ecommerce.ecommerce.service;

import com.ecommerce.ecommerce.model.Customer;
import com.ecommerce.ecommerce.model.Product;
import com.ecommerce.ecommerce.model.Purchase;
import com.ecommerce.ecommerce.repository.CustomerRepository;
import com.ecommerce.ecommerce.repository.ProductRepository;
import com.ecommerce.ecommerce.repository.PurchaseRepository;

import java.time.LocalDate;
import java.util.List;

public class CustomerService {
	private CustomerRepository customerRepo;
    private ProductRepository productRepo;
    private PurchaseRepository purchaseRepo;
	public CustomerService(CustomerRepository customerRepo, ProductRepository productRepo,
			PurchaseRepository purchaseRepo) {
		super();
		this.customerRepo = customerRepo;
		this.productRepo = productRepo;
		this.purchaseRepo = purchaseRepo;
	}
	
	public Customer addCustomer(Customer c) {
        return customerRepo.save(c);
    }
	 public List<Customer> getAllCustomers() {
	        return customerRepo.findAll();
	    }
	 
	 public String buyProduct(String customerName, String productName, int qty) {

	        Product product = productRepo.findByName(productName);

	       
	        if (product.getQuantity() < qty) {
	            return "Not enough quantity";
	        }  
	        product.setQuantity(product.getQuantity() - qty);
	        productRepo.save(product);

	       
	        Purchase purchase = new Purchase();
	        purchase.setCustomerName(customerName);
	        purchase.setProductName(productName);
	        purchase.setCategory(product.getCategory());
	        purchase.setQuantity(qty);
	        purchase.setPurchaseDate(LocalDate.now());

	        purchaseRepo.save(purchase);

	        return "Product purchased successfully";
	    }
	}

}
