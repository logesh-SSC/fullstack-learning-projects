package com.example.demo.models;

import org.springframework.stereotype.Component;

@Component
public class Wolf implements Mammal {

    @Override
    public void sound() {
        System.out.println("Wolf is howling");
    }
    
}
