package com.example.designpatterhelloworld.decoratorpattern;

// ConcreteDecorator
public class SugarCoffee implements Coffee {
    private final InstantCoffee instantCoffee;

    public SugarCoffee(InstantCoffee instantCoffee) {
        this.instantCoffee = instantCoffee;
    }

    @Override
    public String getDescription() {
        return instantCoffee.getDescription() + "It adds some sugar now.";
    }

    @Override
    public double getPrice() {
        return instantCoffee.getPrice() + 2.0;
    }
}
