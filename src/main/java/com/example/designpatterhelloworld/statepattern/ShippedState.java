package com.example.designpatterhelloworld.statepattern;

// ConcreteState
public class ShippedState implements OrderState {
    @Override
    public void doAction(Order order) {
        System.out.println("Order has been shipped. Waiting for receiving.");
        // After confirming receiving...
        order.setState(new CompletedState());
    }
}
