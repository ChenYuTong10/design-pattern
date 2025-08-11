package com.example.designpatterhelloworld.mediatorpattern;

import java.util.ArrayList;
import java.util.List;

// ConcreteMediator
public class ChatRoom implements Mediator {
    private final List<User> users = new ArrayList<>();

    @Override
    public boolean addUser(User user) {
        return users.add(user);
    }

    @Override
    public void sendMessage(String message, User sender) {
        for (User user : users) {
            if (!user.equals(sender)) {
                user.receive(message, sender);
            }
        }
    }
}
