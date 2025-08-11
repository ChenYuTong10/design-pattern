package com.example.designpatterhelloworld.nullobjectpattern;

// RealObject
public class AdminRole implements Role {
    @Override
    public void fetchData() {
        System.out.println("The user with admin role can fetch any data.");
    }
}
