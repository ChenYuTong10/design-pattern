package com.example.designpatterhelloworld.chainofresponsibilitypattern;

// Handler
public abstract class Validator {
    private Validator next;

    public Validator setNext(Validator next){
        this.next = next;
        return next;
    }

    public final boolean validate(RegisterForm form) {
        if (!check(form)) return false;
        if (next == null) return true;
        return next.validate(form);
    }

    public abstract boolean check(RegisterForm form);
}
