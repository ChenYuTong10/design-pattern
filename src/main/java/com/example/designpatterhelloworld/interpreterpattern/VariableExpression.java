package com.example.designpatterhelloworld.interpreterpattern;

import java.util.Map;

// TerminalExpression
public class VariableExpression implements Expression {
    private final String name;

    public VariableExpression(String name) {
        this.name = name;
    }

    @Override
    public int interpret(Map<String, Integer> context) {
        // get variable name
        return context.get(name);
    }
}
