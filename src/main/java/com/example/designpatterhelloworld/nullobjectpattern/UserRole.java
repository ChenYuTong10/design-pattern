package com.example.designpatterhelloworld.nullobjectpattern;

// RealObject
public class UserRole implements Role {
    @Override
    public void fetchData() {
        System.out.println("The user with user role can only fetch a part of data.");
    }
}
