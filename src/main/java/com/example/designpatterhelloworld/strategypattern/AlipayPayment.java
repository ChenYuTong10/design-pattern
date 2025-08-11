package com.example.designpatterhelloworld.strategypattern;

// ConcreteStrategy
public class AlipayPayment implements PaymentStrategy {
    @Override
    public void pay(int amount) {
        System.out.println("Use alipay payment to pay: ￥" + amount);
    }
}
