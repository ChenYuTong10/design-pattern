package com.example.designpatterhelloworld.statepattern;

// ConcreteState
public class CompletedState implements OrderState {
    @Override
    public void doAction(Order order) {
        System.out.println("The order has been completed, thank you for your purchase!");
    }
}
