package com.example.designpatterhelloworld.mediatorpattern;

// Colleague & ConcreteColleague
public class User {
    private final String name;

    private final Mediator mediator;

    public User(String name, Mediator mediator) {
        this.name = name;
        this.mediator = mediator;
    }

    public void send(String message) {
        System.out.println("User " + name + " sends message: " + message);
        mediator.sendMessage(message, this);
    }

    public void receive(String message, User sender) {
        System.out.println("User " + name + " receives message from "+ sender.name + ": " + message);
    }
}
