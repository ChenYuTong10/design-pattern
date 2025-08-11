package com.example.designpatterhelloworld.statepattern;

// Context
public class Order {
    private OrderState state;

    public Order() {
        state = new PendingState();
    }

    public void setState(OrderState state) {
        this.state = state;
    }

    public void process() {
        state.doAction(this);
    }
}
