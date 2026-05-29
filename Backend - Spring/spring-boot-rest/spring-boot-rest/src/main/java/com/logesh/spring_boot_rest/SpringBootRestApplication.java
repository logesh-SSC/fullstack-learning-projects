package com.logesh.spring_boot_rest;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class SpringBootRestApplication {

	public static void main(String[] args) {
		System.out.println("Inside Main Method");
		SpringApplication.run(SpringBootRestApplication.class, args);
	}

}
