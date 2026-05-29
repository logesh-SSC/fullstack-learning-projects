package com.logesh.student_app;

import org.springframework.web.bind.annotation.RestController;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;



@RestController
public class StudentController {

    @Autowired
    StudentRepo studentRepo;

    @RequestMapping("/getStudent")
    public List<Students> requestMethodName() {

        // return List.of(
        //     new Students(1, "Logesh", 22),
        //     new Students(2, "Kumar", 23),
        //     new Students(3, "Ravi", 21)
        // );

        
        return studentRepo.findAll();
    }

    @RequestMapping("/addStudent")
    public String requestMeth() {

        Students s = new Students();
        s.setName("New Student");   
        s.setAge(20);

        studentRepo.save(s);
        return "Student Added: ";
    }
    
    

}
