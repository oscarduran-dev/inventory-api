package com.oscar.inventoryapi.controller;

import java.util.ArrayList;
import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;

import com.oscar.inventoryapi.model.Product;

@RestController
public class ProductController{
	
	private List<Product> products = new ArrayList<>();
	
	public ProductController(){
		products.add(new Product(1, "Teclado", 450.0, 10));
		products.add(new Product(2, "Mouse", 250.0, 15));
		products.add(new Product(3, "Monitor", 3500.00, 5));
		products.add(new Product(4, "Audifonos", 800.00, 20));
	}
	
	@GetMapping("/products")
	public List<Product> getProducts(){
		
		return products;
	}
	
	@GetMapping("/products/{id}")
	public ResponseEntity<Product> getProductById(@PathVariable int id) {
		for (Product product: products) {
			if (product.getId() == id) {
				return ResponseEntity.ok(product);
			}
		}
		return ResponseEntity.notFound().build();
		
	}
	
	@GetMapping("/products/search")
	public ResponseEntity<List<Product>> searchProducts(@RequestParam String name) {
		List<Product> coincidencias = new ArrayList<>();
		for(Product product: products) {
			if(product.getName().equalsIgnoreCase(name)) {
				coincidencias.add(product);
			}
			
		}
		return ResponseEntity.ok(coincidencias);
		
	}
	
	@PostMapping("/products")
	public ResponseEntity<Product> createProduct(@RequestBody Product product){
		products.add(product);
		return ResponseEntity.status(HttpStatus.CREATED).body(product);
		}
	
	@PutMapping("/products/{id}")
	public ResponseEntity<Product> updateProduct(@PathVariable int id, @RequestBody Product updatedProduct){
		for (Product product: products) {
			if(product.getId()== id) {
				product.setName(updatedProduct.getName());
				product.setPrice(updatedProduct.getPrice());
				product.setStock(updatedProduct.getStock());
				
				return ResponseEntity.ok(product);
			}
		}
		return ResponseEntity.notFound().build();
	}
	
	@DeleteMapping("/products/{id}")
	public ResponseEntity<Product> deleteProduct(@PathVariable int id){
		for(Product product: products) {
			if (product.getId() == id) {
				products.remove(product);
				
				return ResponseEntity.noContent().build();
			}
		}
		return ResponseEntity.notFound().build();
	}
}