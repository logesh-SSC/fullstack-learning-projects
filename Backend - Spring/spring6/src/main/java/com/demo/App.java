package com.demo;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
// import org.springframework.context.support.ClassPathXmlApplicationContext;

import com.demo.config.AppConfig;

public class App {
    public static void main(String[] args) {
        System.out.println("Hello World!");

        ApplicationContext context = new AnnotationConfigApplicationContext(AppConfig.class);

        Animal animal = context.getBean(Animal.class);
        animal.eat();

        /*Dog dog = context.getBean("dogmethod",Dog.class);
        dog.sound();

        Dog dog2 = context.getBean("dogObj",Dog.class);
        dog2.sound();

        Dog dog3 = context.getBean("myDog",Dog.class);
        dog3.sound();*/

        /*ApplicationContext context = new ClassPathXmlApplicationContext("spring.xml");
        Animal animal = (Animal) context.getBean("animal");
        animal.eat();

        Animal animal2 = context.getBean("animal", Animal.class);
        animal2.eat();

        Animal animal3 = context.getBean(Animal.class);
        animal3.eat();*/
    }
}
