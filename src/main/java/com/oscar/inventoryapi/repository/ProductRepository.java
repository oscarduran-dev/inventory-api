package com.oscar.inventoryapi.repository;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Repository;

import com.oscar.inventoryapi.model.Product;

@Repository
public class ProductRepository {

	private final List<Product> products = new ArrayList<>();
	
	public ProductRepository() {
		products.add(new Product(1, "Teclado", 450.0, 10));
		products.add(new Product(2, "Mouse", 250.0, 15));
		products.add(new Product(3, "Monitor", 3500.00, 5));
		products.add(new Product(4, "Audifonos", 800.00, 20));
	}

	private int nextId = 5;
	
	public Product save(Product product) {
		product.setId(nextId++);
		products.add(product);
		return product;
	}
	
	public List<Product> findAll(){
		return new ArrayList<>(products);
	}
	
	public Product findById(int id) {
		for (Product product: products) {
			if(product.getId() == id) {
				return product;
			}
			
		}
		return null;
	}
	public List<Product> findByName(String name){
		List<Product> coincidences = new ArrayList<>();
		for (Product product: products) {
			if(product.getName().equalsIgnoreCase(name)) {
				coincidences.add(product);
			}
		}
		return coincidences;
	}
	public boolean deleteById(int id) {
		return products.removeIf(product -> product.getId() == id);
	}
}
