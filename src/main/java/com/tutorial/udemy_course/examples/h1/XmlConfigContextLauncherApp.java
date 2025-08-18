package com.tutorial.udemy_course.examples.h1;

//import com.tutorial.udemy_course.game.GameRunnner;
import com.tutorial.udemy_course.game.GameRunnner;
import org.springframework.context.support.ClassPathXmlApplicationContext;
import java.util.Arrays;

public class XmlConfigContextLauncherApp {
    public static void main(String[] args) {
        try(var context = new ClassPathXmlApplicationContext("contextConfiguration.xml")){
            Arrays.stream(context.getBeanDefinitionNames()).forEach(System.out::println);
            System.out.println(context.getBean("name"));
            System.out.println(context.getBean("age"));
            System.out.println(context.getBean("game"));
            context.getBean(GameRunnner.class).run();
        }
    }
}
