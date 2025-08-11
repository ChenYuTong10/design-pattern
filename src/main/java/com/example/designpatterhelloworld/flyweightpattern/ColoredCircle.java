package com.example.designpatterhelloworld.flyweightpattern;

// ConcreteFlyweight
public class ColoredCircle implements Circle {
    private final String color;

    public ColoredCircle(String color) {
        this.color = color;
    }

    @Override
    public void draw(int x, int y, int radius) {
        System.out.printf("Drawing %s circle at (%d, %d) with radius %d\n", color, x, y, radius);
    }
}
