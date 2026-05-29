package com.logesh.spring_sec_demo.controller;

import java.util.ArrayList;
import java.util.List;

import org.springframework.web.bind.annotation.RestController;

import com.logesh.spring_sec_demo.model.Student;

import jakarta.servlet.http.HttpServletRequest;

import org.springframework.security.web.csrf.CsrfToken;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;



@RestController
public class StudentController {

    List<Student> studentsList = new ArrayList<>(List.of(
    new Student(1, "Logesh", "Java"), 
    new Student(2, "Dharan", "Python"), 
    new Student(3, "Kumar", "JavaScript"), 
    new Student(4, "Suresh", "React")
));

        @GetMapping("csrf")
        public CsrfToken getCsrfToken(HttpServletRequest request) {
            return (CsrfToken) request.getAttribute("_csrf");
        }

        @GetMapping("students")
        public List<Student> getAllStudents() {
            return studentsList;
        }

        @PostMapping("students")
        public void saveStudent(@RequestBody Student student) {
            studentsList.add(student);
        }

}
