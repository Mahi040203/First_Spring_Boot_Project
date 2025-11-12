package com.firstspringboot.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

import com.firstspringboot.DAO.CustomerDAO;
import com.firstspringboot.entity.CustomerDetails;
import com.firstspringboot.service.CustomerService;

import jakarta.servlet.http.HttpSession;

@Controller
public class CustomerController {
	
	
	@Autowired
	CustomerService customerService;
	//CustomerDAO customerDAO;
	
	
	@RequestMapping("/registrationPage")
	public String customerRegistrationPage()
	{
		return "CustomerRegistration";
	}
	
	//@ResponseBody
	@RequestMapping("/registration")
	public String customerRegistration(CustomerDetails customerDetails,Model model)
	{
		customerService.customerRegistrationDetails(customerDetails);
		return "redirect:/selectallcustomerdetails";
	}
	@RequestMapping("/selectallcustomerdetails")
	public String getAllCustomerDetails(Model model) {
		List<CustomerDetails> allCustomerDetails=customerService.selectAllCustomerDetails();
		model.addAttribute("allCustomerDetails",allCustomerDetails);
		return "AllCustomerDetails";
		
	}
	@RequestMapping("/deletecustomer")
	public String deleteCustomerDetails(@RequestParam("emailid") String emailid)
	{
		customerService.deleteCustomerByUsingEmailId(emailid);
		return "redirect:/selectallcustomerdetails";
	}
	@RequestMapping("/getcustomer")
	public String getCustomerDetails(@RequestParam("emailid") String emailid,Model model) {
		CustomerDetails customerDetails = customerService.getCustomer(emailid);
		model.addAttribute("get",customerDetails);
		return "UpdateCustomer";
	}

	//@ResponseBody
	@RequestMapping("/updatedetails")
	public String updateCustomerDetails(CustomerDetails customerDetails) //need make use name attribute in html inorder to store the details in object
	{
		customerService.updateCustomerDetails(customerDetails);
		return "redirect:/selectallcustomerdetails";
	}
	
	@RequestMapping("/getbyname")
	public String getCustomerByUsingName(@RequestParam("customername") String name,Model model) 
	{
		List<CustomerDetails> customerName=customerService.getCustomerByUsingCustomerName(name);
		model.addAttribute("allCustomerDetails", customerName);
		return "AllCustomerDetails";
	}
	
	@RequestMapping("/filtercustomerdetails")
	public String findByCustomernameOrCustomeremailidOrGenderOrPasswordOrAddress(@RequestParam("filter") String filter,Model model)
	{
		List<CustomerDetails> list=customerService.findByCustomernameOrCustomeremailidOrGenderOrPasswordOrAddress(filter);
		model.addAttribute("allCustomerDetails", list);
		return "AllCustomerDetails";
	}
	
	
	@RequestMapping("/customervalidation")
	public String validateCustomerCredentials(@RequestParam("customeremailid")String emailid,@RequestParam("password")String password,Model model,HttpSession session) 
	{
		CustomerDetails singleObject=customerService.findByCustomeremailidAndPassword(emailid, password);
			if(singleObject!=null)
				{
					model.addAttribute("customer", singleObject);
					session.setAttribute("customeremailid", emailid);
					//System.out.println(singleObject);
					return "forward:/displayproductdetails";
				}
			else
			{
				return "CustomerLogin";
			}
			
	}
	@RequestMapping("/customerLogin")
	public String loginCustomer()
	{
		return "CustomerLogin";
	}
	
	
}
