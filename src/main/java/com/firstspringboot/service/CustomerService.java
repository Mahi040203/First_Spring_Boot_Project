package com.firstspringboot.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.firstspringboot.DAO.CustomerDAO;
import com.firstspringboot.config.EmailConfig;
import com.firstspringboot.entity.CustomerDetails;
import com.firstspringboot.exception.CustomerException;

@Service //this is used specify the class as service class && to create the bean of the class
public class CustomerService {
	
	@Autowired
	CustomerDAO customerDAO;
	
	@Autowired
	EmailConfig emailConfig;
	
	public CustomerDetails customerRegistrationDetails(CustomerDetails customerDetails)
	{
		List<CustomerDetails> allcustomerdetail=customerDAO.selectAllCustomerDetails();
		
	//Object creation for validated data to insert into the database via DAO class using save();
		CustomerDetails insertcustomerdetails=new CustomerDetails();
		int emailcount=0;
		for (CustomerDetails customerDetails2 : allcustomerdetail) {
			if (customerDetails2.getCustomeremailid().equals(customerDetails.getCustomeremailid())) {
				emailcount++;
			}
		}
		if (emailcount==0) {
			insertcustomerdetails.setCustomeremailid(customerDetails.getCustomeremailid());
			
		} else {
			
			throw new CustomerException("EmailId is Already Exists");
		}
		int mobileCount=0;
		
		for (CustomerDetails customerDetails2 : allcustomerdetail) {
			if (customerDetails2.getMobilenumber()==customerDetails.getMobilenumber()) {
				mobileCount++;
			}
		}
		if (mobileCount==0) {
			insertcustomerdetails.setMobilenumber(customerDetails.getMobilenumber());
			
		} else {
			throw new CustomerException("MobileNumber is Already Exists");

		}
		insertcustomerdetails.setCustomername(customerDetails.getCustomername());
		insertcustomerdetails.setGender(customerDetails.getGender());
		insertcustomerdetails.setPassword(customerDetails.getPassword());
		insertcustomerdetails.setAddress(customerDetails.getAddress());
		
		emailConfig.sendTextAsaResponse
		(insertcustomerdetails.getCustomeremailid(),"E_Shopping Registration",
		 "Hii raa pooka...  "+insertcustomerdetails.getCustomername()+", Your Registration is Successfull...! raa Unga...😎😎");
		
		return customerDAO.insertCustomerDetails(insertcustomerdetails);
		
	}
	
	public List<CustomerDetails> selectAllCustomerDetails() {
		return customerDAO.selectAllCustomerDetails();
	}
	
	public void deleteCustomerByUsingEmailId(String emailid) {
		customerDAO.removeCustomerByUsingEmailId(emailid);
	}
	public CustomerDetails  getCustomer(String emailid) {
		return customerDAO.getCustomerDetails(emailid);
	}
	public CustomerDetails updateCustomerDetails(CustomerDetails customerDetails) 
	{
		return customerDAO.updateCustomerDetailsInDataBase(customerDetails);
	}
	
	public List<CustomerDetails> getCustomerByUsingCustomerName(String name)
	{
		return customerDAO.getCustomerByUsingName(name);
	}
	
	public List<CustomerDetails> findByCustomernameOrCustomeremailidOrGenderOrPasswordOrAddress(String filter)
	{
		return customerDAO.findByCustomernameOrCustomeremailidOrGenderOrPasswordOrAddress(filter);
	}
	
	public CustomerDetails findByCustomeremailidAndPassword(String emailid,String password)
	{
		return customerDAO.findByCustomeremailidAndPassword(emailid, password);
	}
	
}
