package com.tutorial.udemy_course.game;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

@Component
public class GameRunnner {
    GamingConsole game;

    // Constructore depebdency injection
    public GameRunnner(@Qualifier("SuperContraGameQ") GamingConsole game) {
        this.game = game;
    }

    public void run() {
        System.out.println("Game Started:" + game);
        game.up();
        game.down();
        game.left();
        game.right();
    }
}
