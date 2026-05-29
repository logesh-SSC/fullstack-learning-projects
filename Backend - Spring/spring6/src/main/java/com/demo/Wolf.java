package com.demo;

import org.springframework.stereotype.Component;

@Component
public class Wolf implements Mammal {

    @Override
    public void sound() {
        System.out.println("Wolf is howling");
    }
    
}
