package com.example.designpatterhelloworld.statepattern;

// ConcreteState
public class PendingState implements OrderState {
    @Override
    public void doAction(Order order) {
        System.out.println("Order is waiting for payment.");
        // After paying...
        order.setState(new PaidState());
    }
}
