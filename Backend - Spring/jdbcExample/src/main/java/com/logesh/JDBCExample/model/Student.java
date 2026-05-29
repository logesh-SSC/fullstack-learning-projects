package com.logesh.JDBCExample.model;

import org.springframework.stereotype.Component;

@Component
public class Student {
    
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
