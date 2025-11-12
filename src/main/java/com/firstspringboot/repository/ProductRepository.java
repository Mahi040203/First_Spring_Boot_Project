package com.firstspringboot.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.firstspringboot.entity.CustomerDetails;
import com.firstspringboot.entity.ProductDetails;

public interface ProductRepository extends JpaRepository<ProductDetails,Integer> {
	
	List<ProductDetails> readByProductnameOrBrandOrCategory(String data1,String data2,String data3);
	
	 ProductDetails readByProductid(int productid);

}
