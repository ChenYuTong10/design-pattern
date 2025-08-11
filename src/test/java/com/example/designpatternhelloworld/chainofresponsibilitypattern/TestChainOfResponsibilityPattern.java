package com.example.designpatternhelloworld.chainofresponsibilitypattern;

import com.example.designpatterhelloworld.chainofresponsibilitypattern.EmailValidator;
import com.example.designpatterhelloworld.chainofresponsibilitypattern.PasswordValidator;
import com.example.designpatterhelloworld.chainofresponsibilitypattern.RegisterForm;
import com.example.designpatterhelloworld.chainofresponsibilitypattern.Validator;
import org.junit.jupiter.api.Test;

// Client
public class TestChainOfResponsibilityPattern {
    @Test
    public void testChainOfResponsibilityPattern() {
        RegisterForm form = new RegisterForm("alice@openai.com", "1234");

        Validator validatorChain = new EmailValidator()
                .setNext(new PasswordValidator());
        boolean result = validatorChain.validate(form);
        if (result) {
            System.out.println("Passed!");
        } else {
            System.out.println("Failed!");
        }
    }
}
