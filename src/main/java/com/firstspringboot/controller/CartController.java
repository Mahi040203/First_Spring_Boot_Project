package com.firstspringboot.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.firstspringboot.entity.CartDetails;
import com.firstspringboot.service.CartService;

@Controller
public class CartController {
	
	@Autowired
	CartService cartService;
	
	@RequestMapping("/addProductPage")
	public String displayCart()
	{
		return "DisplayAllProducts";
	}
	
	
	@RequestMapping("/addToYourCart")
	public String insertCartItems(@RequestParam("productid") int productId,@RequestParam("customeremailid") String emailid)
	{
			CartDetails addCart=new CartDetails();
			addCart.setProductId(productId);
			addCart.setEmailid(emailid);
			cartService.insertcartDetails(addCart);
			return "redirect:/displayproductdetails";
	}
	
	
	@RequestMapping("/addItems")
	public String diplayCartDetails(Model model)
	{
		List<CartDetails> cartDetails=cartService.getCartItems();
		model.addAttribute("addToCart", cartDetails);
		return "CartDetails";
		
	}
	
}
