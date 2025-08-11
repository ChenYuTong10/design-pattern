package com.example.designpatternhelloworld.strategypattern;

import com.example.designpatterhelloworld.strategypattern.AlipayPayment;
import com.example.designpatterhelloworld.strategypattern.CreditCardPayment;
import com.example.designpatterhelloworld.strategypattern.Payment;
import com.example.designpatterhelloworld.strategypattern.WechatPayment;
import org.junit.jupiter.api.Test;

public class TestStrategyPattern {
    @Test
    public void testStrategyPattern() {
        final int amount = 100;

        Payment wechatPayment = new Payment(new WechatPayment());
        wechatPayment.pay(amount);

        Payment alipayPayment = new Payment(new AlipayPayment());
        alipayPayment.pay(amount);

        Payment creditCardPayment = new Payment(new CreditCardPayment());
        creditCardPayment.pay(amount);
    }
}
