package com.tutorial.udemy_course.examples.d1;

import java.util.Arrays;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Component;

@Component
class ClassA{}

@Component
@Lazy
class ClassB{
    ClassA classA;
    public ClassB(ClassA classA) {
        // Business logic
        System.out.println("ClassB initializiation logic");
        this.classA = classA;
    }
    public void doSomething(){
        System.out.println("doSomething");
    }
}

@Configuration
@ComponentScan
public class LazyInitLauncherApp {
    public static void main(String[] args) {
        try(var context = new AnnotationConfigApplicationContext(LazyInitLauncherApp.class)){
            Arrays.stream(context.getBeanDefinitionNames()).forEach(System.out::println);
            System.out.println("initialization complete");
            context.getBean(ClassB.class).doSomething();
        }
    }
}
