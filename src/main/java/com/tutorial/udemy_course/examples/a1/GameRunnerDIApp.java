package com.tutorial.udemy_course.examples.a1;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;
// import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;

import java.util.Arrays;

// These classes should exist in individual files
@Component
class YourBusinessClass {
    // "Field-based dependency injection"
    // @Autowired
    Dependency1 dependency1;
    // @Autowired
    Dependency2 dependency2;

    // "Setter-based dependency injection"
    // @Autowired
    // public void setDependency1(Dependency1 dependency) {
    //     this.dependency1 = dependency;
    // }
    // @Autowired
    // public void setDependency2(Dependency2 dependency) {
    //     this.dependency2 = dependency;
    // }

    // "Constructor-based dependency injection"
    // @Autowired - Annotation not necessary if Constructor includes all dependencies
    public YourBusinessClass(Dependency1 dependency1, Dependency2 dependency2) {
        super();
        System.out.println("Constructor-based dependency injection");
        this.dependency1 = dependency1;
        this.dependency2 = dependency2;
    }

    public String toString() {
        return "Using " + dependency1 + " and " + dependency2;
    }
}
@Component
class Dependency1 {}
@Component
class Dependency2 {}

@Configuration
@ComponentScan //Current package is scanned by default
public class GameRunnerDIApp {
    public static void main(String[] args) {
        try(var context = new AnnotationConfigApplicationContext(GameRunnerDIApp.class)){
            Arrays.stream(context.getBeanDefinitionNames()).forEach(System.out::println);
            System.out.println(context.getBean(YourBusinessClass.class));
        }
    }
}
