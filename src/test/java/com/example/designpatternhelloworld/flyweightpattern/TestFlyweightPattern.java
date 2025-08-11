package com.example.designpatternhelloworld.flyweightpattern;

import com.example.designpatterhelloworld.flyweightpattern.Circle;
import com.example.designpatterhelloworld.flyweightpattern.CircleFactory;
import org.junit.jupiter.api.Test;

// Client
public class TestFlyweightPattern {
    private static final String[] colors = {"red", "green", "blue", "black", "white"};

    private static int randX() {
        return  (int) (Math.random() * 100);
    }

    private static int randY() {
        return  (int) (Math.random() * 100);
    }

    @Test
    public void testFlyweightPattern() {
        for (int i = 0; i < 10; i++) {
            String color = colors[i % colors.length];
            Circle circle = CircleFactory.getCircle(color);
            circle.draw(randX(), randY(), 10);
        }
    }
}
