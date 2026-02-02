package com.example.demo;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.ComponentScan;

/**
 * The type Lease a car application.
 */
@SpringBootApplication
@ComponentScan(basePackages = {"com.example.demo", "com.example.demo.mapper"})

public class LeaseACarApplication {

	/**
	 * The entry point of application.
	 *
	 * @param args the input arguments
	 */
	public static void main(String[] args) {
		SpringApplication.run(LeaseACarApplication.class, args);
	}

}
