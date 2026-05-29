package com.logesh.JDBCExample.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.logesh.JDBCExample.model.Student;
import com.logesh.JDBCExample.repo.StudentRepo;

@Service
public class StudentService {

    private StudentRepo studentRepo;    

    public StudentRepo getStudentRepo() {
        return studentRepo;
    }

    @Autowired
    public void setStudentRepo(StudentRepo studentRepo) {
        this.studentRepo = studentRepo;
    }

    public void saveStudent(Student s1) {
        studentRepo.save(s1);
    }

    public List<Student> getAllStudents() {
        return studentRepo.findAll();
    }
    
}
