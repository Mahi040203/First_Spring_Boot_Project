package com.firstspringboot.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
@ToString
@Entity
public class ProductDetails {
	
	@Id
	private int productid;
	private String productname;
	private String brand;
	private double price;
	private int quantity;
	private double discount;
	private String category;
	
	
	
}
