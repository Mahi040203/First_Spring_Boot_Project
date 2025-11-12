package com.firstspringboot.DAO;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;
import org.springframework.web.bind.annotation.RequestMapping;

import com.firstspringboot.entity.CustomerDetails;
import com.firstspringboot.entity.ProductDetails;
import com.firstspringboot.repository.CustomerRepository;
import com.firstspringboot.repository.ProductRepository;


@Repository
public class ProductDAO {
	
	@Autowired
	ProductRepository productRepository;

	public ProductDetails insertProductDetails(ProductDetails productDetails)
	{
		ProductDetails products=productRepository.save(productDetails);
		return products;
	}
	
	public List<ProductDetails> selectAllProductDetails()
	{
		List<ProductDetails> listOfProductDetails=productRepository.findAll();
		return listOfProductDetails;
	}
	
	public List<ProductDetails> readByProductnameBrandCategory(String data)
	{
		return productRepository.readByProductnameOrBrandOrCategory(data, data, data);
	}
	
	public ProductDetails getByproductId(int productid)
	{
		return productRepository.readByProductid(productid);
	}
	

}
