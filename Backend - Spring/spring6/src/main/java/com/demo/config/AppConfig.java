package com.demo.config;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Primary;
import org.springframework.context.annotation.Scope;

import com.demo.Animal;
import com.demo.Dog;
import com.demo.Mammal;
import com.demo.Wolf;

@Configuration
@ComponentScan("com.demo")
public class AppConfig {

    /*@Bean
    public Animal animal(@Autowired Mammal mammal) //@Qualifier("wolfFunction") 
    {
        Animal animal = new Animal();
        animal.setMammal(mammal);
        return animal;
    }

    @Bean(name = {"dogObj","myDog"})
    @Scope ("prototype")
    public Dog dog() {
        return new Dog();
    }

    @Bean
    public Dog dogmethod() {
        return new Dog();
    }

    @Bean
    @Primary
    public Wolf wolfFunction() {
        return new Wolf();
    }*/
    
}
