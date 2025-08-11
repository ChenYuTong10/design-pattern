package com.example.designpatterhelloworld.flyweightpattern;

import java.util.HashMap;
import java.util.Map;

// FlyweightFactory
public class CircleFactory {
    private static final Map<String, Circle> cache = new HashMap<>();

    public static Circle getCircle(String color) {
        if (!cache.containsKey(color)) {
            cache.put(color, new ColoredCircle(color));
            System.out.println("Created circle with color: " + color);
        }
        return cache.get(color);
    }
}
