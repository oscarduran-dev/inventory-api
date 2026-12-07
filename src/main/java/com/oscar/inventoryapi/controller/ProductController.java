package com.oscar.inventoryapi.controller;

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

import com.oscar.inventoryapi.dto.ProductRequestDTO;
import com.oscar.inventoryapi.dto.ProductResponseDTO;
import com.oscar.inventoryapi.service.ProductService;

import jakarta.validation.Valid;

@RestController
public class ProductController{
	
	private final ProductService productService;
	
	public ProductController(ProductService productService){
		this.productService = productService;
	}
	
	@GetMapping("/products")
	public List<ProductResponseDTO> getProducts(){
		return productService.getProduct();
	}
	
	
	@GetMapping("/products/{id}")
	public ResponseEntity<ProductResponseDTO> getProductById(@PathVariable int id) {
		ProductResponseDTO product = productService.getProductById(id);
		
		return ResponseEntity.ok(product);
	}
	
	
	@GetMapping("/products/search")
	public ResponseEntity<List<ProductResponseDTO>> searchProduct(@RequestParam String name) {
		List<ProductResponseDTO> coincidences = productService.searchProduct(name);
		
		return ResponseEntity.ok(coincidences);
	}
	
	
	@PostMapping("/products")
	public ResponseEntity<ProductResponseDTO> createProduct(@Valid @RequestBody ProductRequestDTO productRequestDTO){
		ProductResponseDTO response = productService.createProduct(productRequestDTO);
		return ResponseEntity.status(HttpStatus.CREATED).body(response);
	}
	
	
	@PutMapping("/products/{id}")
	public ResponseEntity<ProductResponseDTO> updateProduct(
			 @PathVariable int id, @Valid @RequestBody ProductRequestDTO updatedProduct){
		ProductResponseDTO product = productService.updateProduct(id, updatedProduct);
		
		return ResponseEntity.ok(product);
	}
	
	@DeleteMapping("/products/{id}")
	public ResponseEntity<Void> deleteProduct(@PathVariable int id){
		productService.deleteProduct(id);
		return ResponseEntity.noContent().build();
	}
}