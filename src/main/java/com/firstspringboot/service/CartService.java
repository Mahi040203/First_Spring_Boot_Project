package com.firstspringboot.service;


import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.firstspringboot.DAO.CartDAO;
import com.firstspringboot.entity.CartDetails;

@Service
public class CartService {
	
	@Autowired
	CartDAO cartDAO;
	
	
	
	public void insertcartDetails(CartDetails cartDetails)
	{
		List<CartDetails> cartdetails=cartDAO.getAllItems();
		boolean exists=false;
		for (CartDetails cartDetails2 : cartdetails) {
			if (cartDetails2.getProductId()==cartDetails.getProductId() && cartDetails2.getEmailid().equals(cartDetails.getEmailid())) {
				exists=true;
			}
			if (!exists) {
				cartDAO.insertCartDetails(cartDetails);
			}
		}
		  
	}
	
	
	public List<CartDetails> getCartItems()
	{
		return cartDAO.getAllItems();
	}
	

}
