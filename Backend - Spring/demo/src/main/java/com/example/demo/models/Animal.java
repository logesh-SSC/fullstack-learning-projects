package com.example.demo.models;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

@Component
public class Animal {

    @Autowired
    @Qualifier("wolf")
    private Mammal mammal;

    public void setMammal(Mammal mammal) {
        this.mammal = mammal;
    }

    public Mammal getMammal() {
        return mammal;
    }
    
    
    public void eat() {
        System.out.println("Animal is eating");
        mammal.sound();
    }
}
