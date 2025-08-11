package com.example.designpatterhelloworld.statepattern;

// ConcreteState
public class PaidState implements OrderState {
    @Override
    public void doAction(Order order) {
        System.out.println("Order has been paid. Waiting for shipping.");
        // After shipping...
        order.setState(new ShippedState());
    }
}
