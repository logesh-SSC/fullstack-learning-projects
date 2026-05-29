package com.logesh.JDBCExample;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

import com.logesh.JDBCExample.model.Student;
import com.logesh.JDBCExample.service.StudentService;

@SpringBootApplication
public class JdbcExampleApplication {

	public static void main(String[] args) {
		ApplicationContext context = SpringApplication.run(JdbcExampleApplication.class, args);
		
		System.out.println("Hello World");

		Student s1 = context.getBean(Student.class);
		s1.setRollNo(104);
		s1.setName("Logesh");
		s1.setmark(87);	
		System.out.println(s1);

		StudentService studentService = context.getBean(StudentService.class);
		studentService.saveStudent(s1);

		System.out.println("All students:");
		System.out.println(studentService.getAllStudents());
		
	}

}
