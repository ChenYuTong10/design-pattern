package com.example.designpatterhelloworld.strategypattern;

// ConcreteStrategy
public class WechatPayment implements PaymentStrategy {
    @Override
    public void pay(int amount) {
        System.out.println("Use wechat payment to pay: ￥" + amount);
    }
}
