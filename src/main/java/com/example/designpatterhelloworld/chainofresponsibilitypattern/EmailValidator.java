package com.example.designpatterhelloworld.chainofresponsibilitypattern;

import java.util.regex.Pattern;

// ConcreteHandler
public class EmailValidator extends Validator {
    private static final Pattern EMAIL_PATTERN =
            Pattern.compile("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$");

    @Override
    public boolean check(RegisterForm form) {
        if (!EMAIL_PATTERN.matcher(form.email()).matches()) {
            System.out.println("Invalid email address");
            return false;
        }
        return true;
    }
}
