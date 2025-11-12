package com.firstspringboot.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

import com.firstspringboot.entity.ProductDetails;
import com.firstspringboot.service.ProductService;

@Controller
public class ProductController {
	
	@Autowired
	ProductService productService;
	
	
	@RequestMapping("/addProducts")
	public String addProducts()
	{
		
		return "AddProducts";
	}
	
	@RequestMapping("/productdetails")
	public String productDetail(ProductDetails productDetails)
	{
		productService.insertProductDetails(productDetails);
		return "AddProducts";
	}
	
	@RequestMapping("/displayproductdetails")
	public String getAllProductDetails(Model model)
	{
		List<ProductDetails> listOfProductDetails=productService.selectAllProductDetails();
		model.addAttribute("allproducts", listOfProductDetails);
		return "DisplayAllProducts";
	}
	
	@RequestMapping("/filteredData")
	public String readByProductnameBrandCategory(@RequestParam("fetch") String data,Model model)
	{
		List<ProductDetails> filteredData=productService.readByProductnameBrandCategory(data);
		model.addAttribute("allproducts", filteredData);
		return "DisplayAllProducts";
	}
	

	
	@RequestMapping("/getproductId")
	public String getByProductId(@RequestParam("productid") int productid,Model model)
	{
		ProductDetails productDetails= productService.getByProductId(productid);
		model.addAttribute("productById", productDetails);
		return "ForPurchase";
	}
	
	@RequestMapping("/purchase")
	public ProductDetails purchaseDetails(ProductDetails productDetails)
	{
		return productDetails;
	}
	
	@RequestMapping("/PaymentMode")
	public String paymentDetails(ProductDetails productDetails,Model model)
	{
		
		//double productprice=productDetails.getPrice();
		model.addAttribute("productprice", productDetails);
		return "PaymentPage";
	}
	
}
