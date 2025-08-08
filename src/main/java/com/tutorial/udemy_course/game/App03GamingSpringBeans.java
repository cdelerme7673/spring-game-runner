package com.tutorial.udemy_course.game;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class App03GamingSpringBeans {
    public static void main(String[] args) {

        try(var context = new AnnotationConfigApplicationContext(GamingConfig.class)){
            context.getBean(GamingConsole.class).up();
            context.getBean(GameRunnner.class).run();
        }

    }
}
