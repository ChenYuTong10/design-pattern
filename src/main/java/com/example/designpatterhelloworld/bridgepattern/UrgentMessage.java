package com.example.designpatterhelloworld.bridgepattern;

// RefinedAbstraction
public class UrgentMessage extends Message {
    public UrgentMessage(MessageSender sender) {
        super(sender);
    }

    @Override
    public void send(String message) {
        sender.send("[URGENT]: " + message);
    }
}
