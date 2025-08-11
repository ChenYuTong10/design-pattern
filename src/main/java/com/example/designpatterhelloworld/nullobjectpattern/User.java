package com.example.designpatterhelloworld.nullobjectpattern;

// Context
public class User {
    private final Role role;

    public User(Role role) {
        this.role = role;
    }

    public void doAction() {
        role.fetchData();
    }
}
