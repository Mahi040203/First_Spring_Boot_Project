package com.firstspringboot.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;

import com.firstspringboot.entity.EmployeeDetails;

@Controller
public class EmployeeController {
	
	@RequestMapping("/registrations")
	public String employeeRegistration() {
		return "EmployeeRegistration";
	}
	
	@ResponseBody
	@RequestMapping("/empdetails")
	public EmployeeDetails empDetails(EmployeeDetails empdetails)
	{
		return empdetails;
	}

}
