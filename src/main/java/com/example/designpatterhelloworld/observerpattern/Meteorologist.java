package com.example.designpatterhelloworld.observerpattern;

import java.util.ArrayList;
import java.util.List;

// ConcreteSubject
public class Meteorologist implements Subject {
    private final List<Endpoint> endpoints = new ArrayList<>();

    @Override
    public void attach(Endpoint endpoint) {
        endpoints.add(endpoint);
    }

    @Override
    public void detach(Endpoint endpoint) {
        endpoints.remove(endpoint);
    }

    @Override
    public void notifyObservers(String weather) {
        for (Endpoint endpoint : endpoints) {
            endpoint.update(weather);
        }
    }
}
