package com.tutorial.udemy_course.game;

import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

@Component
@Primary
public class MarioGame implements GamingConsole {
    @Override
    public void up() { System.out.println("Mario Game Up"); }

    @Override
    public void down() { System.out.println("Mario Game Down"); }

    @Override
    public void left() { System.out.println("Mario Game Left"); }

    @Override
    public void right() { System.out.println("Mario Game Right"); }
}
