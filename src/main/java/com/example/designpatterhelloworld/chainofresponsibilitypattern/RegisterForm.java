package com.example.designpatterhelloworld.chainofresponsibilitypattern;

public record RegisterForm(String email, String password) {
    @Override
    public String toString() {
        return "RegisterForm{" +
                "email='" + email + '\'' +
                ", password='" + password + '\'' +
                '}';
    }
}
