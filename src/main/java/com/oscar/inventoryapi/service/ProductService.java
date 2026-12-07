package com.oscar.inventoryapi.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;

import com.oscar.inventoryapi.dto.ProductRequestDTO;
import com.oscar.inventoryapi.dto.ProductResponseDTO;
import com.oscar.inventoryapi.exception.ProductNotFoundException;
import com.oscar.inventoryapi.model.Product;
import com.oscar.inventoryapi.repository.ProductRepository;

@Service
public class ProductService {

	private final ProductRepository productRepository;
	
	public ProductService(ProductRepository productRepository) {
		this.productRepository = productRepository;
	}
	
	
	
	public List<ProductResponseDTO> mapProductsToResponseDTOs(List<Product> products){
		 List<ProductResponseDTO> converterProducts = new ArrayList<>();
		 for (Product product: products) {
			 ProductResponseDTO converterProduct  = mapToResponseDTO(product);
			 converterProducts.add(converterProduct);
		 }
		 return converterProducts;
	}
	
	public Product mapToProduct(ProductRequestDTO productRequestDTO) {
		return new Product(
		        0,
		        productRequestDTO.getName(),
		        productRequestDTO.getPrice(),
		        productRequestDTO.getStock()
		    );
	}
	
	public ProductResponseDTO mapToResponseDTO(Product product) {
		return new ProductResponseDTO(
		        product.getId(),
		        product.getName(),
		        product.getPrice(),
		        product.getStock()
		    );
	}
	
	public List<ProductResponseDTO> getProduct() {	
		return mapProductsToResponseDTOs(productRepository.findAll());
	}
	
	public ProductResponseDTO getProductById(int id){
		Product product = productRepository.findById(id);
		if(product == null) {
			throw new ProductNotFoundException("Product not found with ID: " + id);
			}
		return mapToResponseDTO(product);
		
	}
	
	public List<ProductResponseDTO> searchProduct(String name) {
		List<Product> coincidences = productRepository.findByName(name);
		return mapProductsToResponseDTOs(coincidences);
	}
	
	public ProductResponseDTO updateProduct(int id, ProductRequestDTO updatedProduct) {
		Product product = productRepository.findById(id);
		if (product ==  null) {
			throw new ProductNotFoundException("Product not found with ID: " + id);
		}
		product.setName(updatedProduct.getName());
		product.setPrice(updatedProduct.getPrice());
		product.setStock(updatedProduct.getStock());
				
		return mapToResponseDTO(product);
	}
		
		
	
	public void deleteProduct(int id) {
		boolean deleted = productRepository.deleteById(id);
		if(!deleted) {
			
			throw new ProductNotFoundException("Product not found with ID: " + id);
		}
	}
	
	public ProductResponseDTO createProduct(ProductRequestDTO productRequestDTO) {
		Product newProduct = mapToProduct(productRequestDTO);
		Product savedProduct = productRepository.save(newProduct);
		return mapToResponseDTO(savedProduct);

	}
}
