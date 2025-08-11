package com.example.designpatterhelloworld.nullobjectpattern;

public class NullRole implements Role {
    @Override
    public void fetchData() {
        System.out.println("No privilege to fetch any data.");
    }
}
