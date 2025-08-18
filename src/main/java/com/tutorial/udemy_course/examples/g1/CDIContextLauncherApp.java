package com.tutorial.udemy_course.examples.g1;

import jakarta.inject.Inject;
import jakarta.inject.Named;
//import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
//import org.springframework.stereotype.Component;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;


import java.util.Arrays;

// @Component
@Named
class DataService{}

//@Component
@Named
class BusinessService{
    private  DataService dataService;

    // @Autowired
    @Inject
    public void setDataService(DataService dataService) {
        System.out.println("setter injection");
        this.dataService = dataService;
    }

    public DataService getDataService() {
        return dataService;
    }
}

@Configuration
@ComponentScan("com.tutorial.udemy_course.examples.g1")
public class CDIContextLauncherApp {
    public static void main(String[] args) {
        try(var context = new AnnotationConfigApplicationContext(CDIContextLauncherApp.class)){
            Arrays.stream(context.getBeanDefinitionNames()).forEach(System.out::println);
            context.getBean(BusinessService.class).getDataService();
        }
    }
}
