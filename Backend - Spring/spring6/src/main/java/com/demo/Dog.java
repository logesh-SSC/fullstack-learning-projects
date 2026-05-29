package com.demo;

import org.springframework.stereotype.Component;

@Component
public class Dog implements Mammal {

    @Override
    public void sound()
    {
        System.out.println("Dog is Barking");
    }
}
