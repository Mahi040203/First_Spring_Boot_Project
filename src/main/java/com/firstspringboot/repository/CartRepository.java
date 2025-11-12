package com.firstspringboot.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.firstspringboot.entity.CartDetails;

public interface CartRepository extends JpaRepository<CartDetails,Integer> {
	
	//int countByCustomeremailid(String email);
}
