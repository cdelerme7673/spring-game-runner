package com.tutorial.udemy_course.examples.f1;

import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.stereotype.Component;

import java.util.Arrays;

@Component
class SimpleClass{
    private DependencyClass dependencyClass;

    public SimpleClass(DependencyClass dependencyClass) {
        super();
        this.dependencyClass = dependencyClass;
        System.out.println("All dependencies are set");
    }

    @PostConstruct
    public void initialize(){
        // Fetch data, etc.
        dependencyClass.getReady();
    }

    @PreDestroy
    public void cleanup(){
        // Close active connections, etc.
        System.out.println("PreDestroy cleanup");
    }
}

@Component
class DependencyClass{
    public void getReady() {
        System.out.println("Execute logic using DependencyClass");
    }
}

@Configuration
@ComponentScan
public class PrePostAnnotationsLauncherApp {
    public static void main(String[] args) {
        try(var context = new AnnotationConfigApplicationContext(PrePostAnnotationsLauncherApp.class)){
            Arrays.stream(context.getBeanDefinitionNames()).forEach(System.out::println);
        }
    }
}
