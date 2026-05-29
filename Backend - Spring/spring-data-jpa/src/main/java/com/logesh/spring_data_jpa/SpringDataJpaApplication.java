package com.logesh.spring_data_jpa;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

@SpringBootApplication
public class SpringDataJpaApplication {

	public static void main(String[] args) {
		ApplicationContext context = SpringApplication.run(SpringDataJpaApplication.class, args);

		StudentRepo studentRepo = context.getBean(StudentRepo.class);

		/*Student s1 = new Student();
		Student s2 = new Student();
		Student s3 = new Student();


		s1.setRollNo(1);
		s1.setName("Logesh");
		s1.setmark(90);

		s2.setRollNo(2);
		s2.setName("Alwin");
		s2.setmark(91);

		studentRepo.save(s1);
		studentRepo.save(s2);
		studentRepo.save(s3);*/

		System.out.println("Find All : " + studentRepo.findAll());

		System.out.println("Find by ID : " + studentRepo.findById(2));

		System.out.println("Find by Name : " + studentRepo.findByName("Logesh"));

		System.out.println("Find by Mark : " + studentRepo.findByMark(90));

	}

}
