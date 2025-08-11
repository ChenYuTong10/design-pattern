package com.example.designpatterhelloworld.bridgepattern;

// RefinedAbstraction
public class NormalMessage extends Message {
    public NormalMessage(MessageSender sender) {
        super(sender);
    }

    @Override
    public void send(String message) {
        sender.send("[NORMAL]: " + message);
    }
}
