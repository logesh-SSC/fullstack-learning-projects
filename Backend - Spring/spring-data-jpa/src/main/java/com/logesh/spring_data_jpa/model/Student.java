package com.logesh.spring_data_jpa.model;

import org.springframework.stereotype.Component;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Component
@Entity
public class Student {
    
    @Id
    private int rollNo;
    private String name;
    private int mark;

    public int getRollNo() {
        return rollNo;
    }

    public void setRollNo(int rollNo) {
        this.rollNo = rollNo;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getmark() {
        return mark;
    }

    public void setmark(int mark) {
        this.mark = mark;
    }

    @Override
    public String toString() {
        return "Student [rollNo=" + rollNo + ", name=" + name + ", mark=" + mark + "]";
    }
}
