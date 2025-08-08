package com.tutorial.udemy_course.game;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class GamingConfig {
    @Bean
    public GamingConsole game(){
        return new PacManGame();
    }
    @Bean
    public GameRunnner run(GamingConsole game){
        return new GameRunnner(game);
    }
}
