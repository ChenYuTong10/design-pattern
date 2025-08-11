package com.example.designpatternhelloworld.statepattern;

import com.example.designpatterhelloworld.statepattern.Order;
import org.junit.jupiter.api.Test;

public class TestStatePattern {
    @Test
    public void testStatePattern() {
        Order order = new Order();
        order.process();
        order.process();
        order.process();
        order.process();
        order.process(); // redundant call
    }
}
