package com.firstspringboot.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.firstspringboot.entity.CustomerDetails;

public interface CustomerRepository extends JpaRepository<CustomerDetails, String> 
{
	List<CustomerDetails> readByCustomername(String name);
	List<CustomerDetails> findByCustomernameOrCustomeremailidOrGenderOrPasswordOrAddress(String filter1,String filter2,String filter3,String filter4,String filter5);
	
	CustomerDetails findByCustomeremailidAndPassword(String emailid,String password);
	
}
