package com.example.designpatterhelloworld.strategypattern;

// ConcreteStrategy
public class CreditCardPayment implements PaymentStrategy {
    @Override
    public void pay(int amount) {
        System.out.println("Use credit card to pay: ￥" + amount);
    }
}
