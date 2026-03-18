package com.ecommerce.ecommerce.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.ecommerce.ecommerce.model.Product;
import com.ecommerce.ecommerce.repository.ProductRepository;

@Service
public class ProductService {
	private ProductRepository repo;

	public ProductService(ProductRepository repo) {
		super();
		this.repo = repo;
	}

	public Product addProduct(Product p) {
		return repo.save(p);
	}

	public List<Product> getAllProducts() {
		return repo.findAll();
	}

	public List<Product> getByCategory(String category) {
		return repo.findByCategory(category);
	}

	public Product getByName(String name) {
		return repo.findByName(name);
	}

}
