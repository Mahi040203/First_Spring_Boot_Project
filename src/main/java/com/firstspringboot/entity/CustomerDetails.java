package com.firstspringboot.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
@ToString
@Entity
public class CustomerDetails {
	
	private String customername;
	@Id
	private String customeremailid;
	private long mobilenumber;
	private String gender;
	private String password;
	private String address;

}
