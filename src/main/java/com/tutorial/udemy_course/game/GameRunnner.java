package com.tutorial.udemy_course.game;

public class GameRunnner {
    GamingConsole game;

    public GameRunnner(GamingConsole game) {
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
