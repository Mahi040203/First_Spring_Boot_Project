package com.firstspringboot.controller;

import java.time.LocalDate;
import java.time.LocalTime;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;

import com.firstspringboot.entity.PaymentDetails;

import jakarta.servlet.http.HttpSession;

@Controller
public class PaymentController {

	@ResponseBody
	@RequestMapping("/paymentinfo")
	public PaymentDetails getPaymentDetails(PaymentDetails paymentDetails,HttpSession session)
	{
		String CustomerEmailId=(String) session.getAttribute("customeremailid");
//		if(CustomerEmailId==null)
//		{
//			return "redirect:/CustomerLogin";
//		}
		System.out.println(CustomerEmailId);
		paymentDetails.setPaymentdate(LocalDate.now());
		paymentDetails.setPaymenttime(LocalTime.now());
		paymentDetails.setCustomeremailid(CustomerEmailId);
		return paymentDetails;
	}
}
