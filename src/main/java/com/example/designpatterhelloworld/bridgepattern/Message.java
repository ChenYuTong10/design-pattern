package com.example.designpatterhelloworld.bridgepattern;

// Abstraction
public abstract class Message {
    protected final MessageSender sender;

    public Message(MessageSender sender) {
        this.sender = sender;
    }

    public abstract void send(String message);
}
