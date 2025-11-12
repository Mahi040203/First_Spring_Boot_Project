package com.firstspringboot.DAO;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.firstspringboot.entity.CartDetails;
import com.firstspringboot.repository.CartRepository;

@Repository
public class CartDAO {	

	@Autowired
	CartRepository cartRepository; 
	
	
	public CartDetails insertCartDetails(CartDetails addToCart)
	{
		CartDetails cartdetails=cartRepository.save(addToCart);
		return cartdetails;
	}
	
	public List<CartDetails> getAllItems()
	{
		 List<CartDetails> cartItems=cartRepository.findAll();
		 return cartItems;
	}
	
	
}
