package com.example.designpatterhelloworld.mediatorpattern;

// Mediator
public interface Mediator {
    boolean addUser(User user);

    void sendMessage(String message, User sender);
}
