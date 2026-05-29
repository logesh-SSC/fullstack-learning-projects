package com.example.demo;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

import com.example.demo.models.Wolf;
import com.example.demo.services.WolfService;

@SpringBootApplication
public class DemoApplication {

	public static void main(String[] args) {
		SpringApplication.run(DemoApplication.class, args);

		ApplicationContext context = SpringApplication.run(DemoApplication.class, args);
		
		WolfService wolfService = context.getBean(WolfService.class);

		Wolf wolf = context.getBean(Wolf.class);
		wolfService.hunt(wolf);

		/*Animal animal = context.getBean(Animal.class);
		animal.eat();*/
	}

}
 