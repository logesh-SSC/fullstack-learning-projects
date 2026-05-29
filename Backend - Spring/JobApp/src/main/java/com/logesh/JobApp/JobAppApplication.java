package com.logesh.JobApp;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class JobAppApplication {

	public static void main(String[] args) {
		System.out.println("Inside Main Method");
		SpringApplication.run(JobAppApplication.class, args);
	}

}
