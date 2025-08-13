package com.tutorial.udemy_course.exercises.business_service;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;

import java.util.Arrays;

@Configuration
@ComponentScan("com.tutorial.udemy_course.exercises.business_service")
public class BusinessServiceApp {

    public static void main(String[] args) {
        try(var context = new AnnotationConfigApplicationContext(BusinessServiceApp.class)){
            Arrays.stream(context.getBeanDefinitionNames()).forEach(System.out::println);
            System.out.println(context.getBean(DataService.class));
            System.out.println(context.getBean(BusinessCalculationService.class).findMax());
        }
    }

}
