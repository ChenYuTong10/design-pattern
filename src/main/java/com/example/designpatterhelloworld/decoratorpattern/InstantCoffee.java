package com.example.designpatterhelloworld.decoratorpattern;

// ConcreteComponent
public class InstantCoffee implements Coffee {
    @Override
    public String getDescription() {
        return "Just a instant coffee.";
    }

    @Override
    public double getPrice() {
        return 10.0;
    }
}
