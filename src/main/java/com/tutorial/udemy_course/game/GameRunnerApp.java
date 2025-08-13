package com.tutorial.udemy_course.game;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;

@Configuration
@ComponentScan("com.tutorial.udemy_course.game")
public class GameRunnerApp {
//    @Bean
//    public GameRunnner run(GamingConsole game){ return new GameRunnner(game); }

    public static void main(String[] args) {
        try(var context = new AnnotationConfigApplicationContext(GameRunnerApp.class)){
            context.getBean(GamingConsole.class).left();
            context.getBean(GameRunnner.class).run();
        }
    }
}
