package com.example.designpatterhelloworld.interpreterpattern;

import java.util.Map;

// AbstractExpression
public interface Expression {
    // The operation of the expression
    int interpret(Map<String, Integer> context); // Context
}
