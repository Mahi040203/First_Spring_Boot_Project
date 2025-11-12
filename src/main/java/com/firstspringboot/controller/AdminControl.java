package com.firstspringboot.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
public class AdminControl {
	
	@RequestMapping("/loginPage")
	public String adminLogin()
	{
		return "AdminLogin";
	}

}
