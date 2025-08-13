package com.tutorial.udemy_course.game;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

@Component
@Qualifier("SuperContraGameQ")
public class SuperContraGame implements GamingConsole {
    @Override
    public void up() { System.out.println("SuperContra Game Up"); }

    @Override
    public void down() { System.out.println("SuperContra Game Down"); }

    @Override
    public void left() { System.out.println("SuperContra Game Left"); }

    @Override
    public void right() { System.out.println("SuperContra Game Right"); }
}
