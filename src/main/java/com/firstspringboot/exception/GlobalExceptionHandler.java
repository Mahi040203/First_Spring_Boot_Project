package com.firstspringboot.exception;

import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseBody;

@ControllerAdvice
public class GlobalExceptionHandler {
	
	//@ResponseBody
	@ExceptionHandler(CustomerException.class)
	public String customerRelatedException(CustomerException customerException,Model model) {
		
		//System.out.println("Called for Customer Related Exception");
	
		String exceptionmsg=customerException.getExceptionmsg();
		model.addAttribute("msg",exceptionmsg);
		return "CustomerRegistration";
		
	}

}
