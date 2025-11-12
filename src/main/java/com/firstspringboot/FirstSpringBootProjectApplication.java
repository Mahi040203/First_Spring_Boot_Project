package com.firstspringboot;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/*It is the combination of @ComponentScan,@EnableAutoconfiguration
 * @SpringBootApplication annotations
 * It is used to run the spring boot application
 * It is used to scan all the component classes
 * It is used to enable auto configuration */

@SpringBootApplication
public class FirstSpringBootProjectApplication {

	public static void main(String[] args) {
		SpringApplication.run(FirstSpringBootProjectApplication.class, args);
	}

}
