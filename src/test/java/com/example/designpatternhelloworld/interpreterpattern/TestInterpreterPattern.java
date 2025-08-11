package com.example.designpatternhelloworld.interpreterpattern;

import com.example.designpatterhelloworld.interpreterpattern.AddExpression;
import com.example.designpatterhelloworld.interpreterpattern.Expression;
import com.example.designpatterhelloworld.interpreterpattern.SubtractExpression;
import com.example.designpatterhelloworld.interpreterpattern.VariableExpression;
import org.junit.jupiter.api.Test;

import java.util.HashMap;
import java.util.Map;

public class TestInterpreterPattern {
    @Test
    public void testInterpreterPattern() {
        // Suppose I have an expression like the following, where a = 1, b = 2, and c = 4.
        // (a + b) - c
        Expression expr = new SubtractExpression(
                new AddExpression(
                        new VariableExpression("a"),
                        new VariableExpression("b")
                ),
                new VariableExpression("c")
        );

        Map<String, Integer> context = new HashMap<>();
        context.put("a", 1);
        context.put("b", 2);
        context.put("c", 4);
        int result = expr.interpret(context);
        System.out.println("result = " + result);
    }
}
