package com.example.designpatterhelloworld.chainofresponsibilitypattern;

// ConcreteHandler
public class PasswordValidator extends Validator {
    @Override
    public boolean check(RegisterForm form) {
        if (form.password() == null || form.password().length() < 6) {
            System.out.println("The password length should be at least 6 characters");
            return false;
        }
        return true;
    }
}
