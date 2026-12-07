package com.oscar.inventoryapi.dto;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.PositiveOrZero;
import jakarta.validation.constraints.Size;

public class ProductRequestDTO {

	@NotBlank @Size(min = 3, max = 60)
	private String name;
	@Positive
	private double price;
	@PositiveOrZero  @Max(1000)
	private int stock;
	
	public ProductRequestDTO(String name, double price, int stock) {
		setName(name);
		setPrice(price);
		setStock(stock);
	}
	public String getName() {
		return name;
		
	}
	public void setName(String name) {
		this.name=name;
	}
	public double getPrice() {
		return price;
	}
	public void setPrice(double price) {
		this.price = price;
	}
	public int getStock() {
		return stock;
	}
	public void setStock(int stock) {
		this.stock = stock;
	}

}
