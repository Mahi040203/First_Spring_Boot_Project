package com.firstspringboot.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.firstspringboot.DAO.ProductDAO;
import com.firstspringboot.entity.ProductDetails;

@Service
public class ProductService {
	
	@Autowired
	ProductDAO productDAO;
	
	ProductDetails insertProducts=new ProductDetails();
	public ProductDetails insertProductDetails(ProductDetails productDetails)
	{
		
		insertProducts.setProductid(productDetails.getProductid());
		insertProducts.setProductname(productDetails.getProductname());
		insertProducts.setBrand(productDetails.getBrand());
		insertProducts.setPrice(productDetails.getPrice());
		insertProducts.setQuantity(productDetails.getQuantity());
		insertProducts.setDiscount(productDetails.getDiscount());
		insertProducts.setCategory(productDetails.getCategory());
		
		return productDAO.insertProductDetails(productDetails);
	}
	
	public List<ProductDetails> selectAllProductDetails()
	{
		List<ProductDetails> listOfProductDetails=productDAO.selectAllProductDetails();
		return listOfProductDetails;
	}
	
	public List<ProductDetails> readByProductnameBrandCategory(String data)
	{
		return productDAO.readByProductnameBrandCategory(data);
	}
	
	public ProductDetails getByProductId(int productid)
	{
		return productDAO.getByproductId(productid);
	}

}
