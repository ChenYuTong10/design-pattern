package com.example.designpatterhelloworld.interpreterpattern;

import java.util.Map;

// NonTerminalExpression
public class AddExpression implements Expression {
    private final Expression left;
    private final Expression right;

    public AddExpression(Expression left, Expression right) {
        this.left = left;
        this.right = right;
    }

    @Override
    public int interpret(Map<String, Integer> context) {
        // add left and right expressions
        return left.interpret(context) + right.interpret(context);
    }
}
