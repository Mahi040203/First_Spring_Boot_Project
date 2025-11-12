package com.firstspringboot.DAO;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.firstspringboot.entity.CustomerDetails;
import com.firstspringboot.repository.CustomerRepository;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
@Repository
public class CustomerDAO {
	
	@Autowired
	CustomerRepository customerRepository;
	public CustomerDetails insertCustomerDetails(CustomerDetails customerDetails) {
		CustomerDetails details=customerRepository.save(customerDetails);
		return details;
	}
	
	public List<CustomerDetails> selectAllCustomerDetails() {
	List<CustomerDetails> listofcustomerdetails=customerRepository.findAll();
		return listofcustomerdetails;
	}
	
	public void removeCustomerByUsingEmailId(String emailid) {
		//customerRepository.deleteById(emailid);
	    Optional<CustomerDetails>	singleObject=  customerRepository.findById(emailid);
	   CustomerDetails customerDetails=  singleObject.get();
		customerRepository.delete(customerDetails);
	}
	
	public CustomerDetails getCustomerDetails(String emailid)
	{
		Optional<CustomerDetails> object=customerRepository.findById(emailid);
		CustomerDetails customerdetails=object.get();
		return customerdetails;
	}
	
	public CustomerDetails updateCustomerDetailsInDataBase(CustomerDetails customerDetails)
	{
		return customerRepository.save(customerDetails);
	}
	 
	public List<CustomerDetails> getCustomerByUsingName(String name)
	{
		return customerRepository.readByCustomername(name);
	}

	public List<CustomerDetails> findByCustomernameOrCustomeremailidOrGenderOrPasswordOrAddress(String filter)
	{
		return customerRepository.findByCustomernameOrCustomeremailidOrGenderOrPasswordOrAddress(filter,filter,filter,filter,filter);
	}
	
	public CustomerDetails findByCustomeremailidAndPassword(String emailid,String password)
	{
		return customerRepository.findByCustomeremailidAndPassword(emailid, password);
		
	}
	
	
}