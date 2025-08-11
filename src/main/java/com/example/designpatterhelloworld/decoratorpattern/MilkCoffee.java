package com.example.designpatterhelloworld.decoratorpattern;

// ConcreteDecorator
public class MilkCoffee extends CoffeeDecorator{
    public MilkCoffee(InstantCoffee instantCoffee) {
        super(instantCoffee);
    }

    @Override
    public String getDescription() {
        return coffee.getDescription() + "It adds a bottle of milk now.";
    }

    @Override
    public double getPrice() {
        return coffee.getPrice() + 6.0;
    }
}
