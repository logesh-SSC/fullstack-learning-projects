package com.logesh.SpringEcom.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HelloController {
    
    @GetMapping("hello")
    public String sayHello() {
        return "Hello, welcome to the Spring E-commerce Application!";
    }

}
