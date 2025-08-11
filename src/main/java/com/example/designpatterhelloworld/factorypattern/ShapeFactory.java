package com.example.designpatterhelloworld.factorypattern;

public class ShapeFactory {
    public Shape getShape(String name) {
        if ("Circle".equalsIgnoreCase(name)) {
            return new Circle();
        }
        if ("Square".equalsIgnoreCase(name)) {
            return new Square();
        }
        if ("Rectangle".equalsIgnoreCase(name)) {
            return new Rectangle();
        }
        return null;
    }
}
