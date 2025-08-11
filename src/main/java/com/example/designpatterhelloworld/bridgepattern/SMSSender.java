package com.example.designpatterhelloworld.bridgepattern;

// ConcreteImplementor
public class SMSSender implements MessageSender {
    @Override
    public void send(String message) {
        System.out.println("SMS send: " + message);
    }
}
