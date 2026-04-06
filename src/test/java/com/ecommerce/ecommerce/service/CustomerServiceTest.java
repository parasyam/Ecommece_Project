package com.ecommerce.ecommerce.service;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

public class CustomerServiceTest {

	@Test
	void testZeroQuantity() {

		CustomerService service = new CustomerService(null, null, null);

		String result = service.buyProduct("Shyam", "Laptop", 0);

		assertEquals("Invalid quantity", result);
	}

	@Test
	void testNegativeQuantity() {

		CustomerService service = new CustomerService(null, null, null);

		String result = service.buyProduct("Shyam", "Laptop", -5);

		assertEquals("Invalid quantity", result);
	}

	@Test
	void testEmptyCoustmer() {
		CustomerService service = new CustomerService(null, null, null);
		String result = service.buyProduct("", null, 4);
		assertEquals("Invalid customer", result);
	}

	@Test
	void testNullCustomer() {
		CustomerService service = new CustomerService(null, null, null);
		String result = service.buyProduct(null, "Laptop", 1);
		assertEquals("Invalid customer", result);
	}

}
