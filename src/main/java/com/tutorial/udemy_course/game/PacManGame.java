package com.tutorial.udemy_course.game;

import org.springframework.stereotype.Component;

@Component
public class PacManGame implements GamingConsole{
    @Override
    public void up() { System.out.println("PacMan Game Up"); }

    @Override
    public void down() { System.out.println("PacMan Game Down"); }

    @Override
    public void left() { System.out.println("PacMan Game Left"); }

    @Override
    public void right() { System.out.println("PacMan Game Right"); }
}
