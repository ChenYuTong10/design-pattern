package com.example.designpatterhelloworld.observerpattern;

// ConcreteObserver
public class TemperaturePlate implements Endpoint {
    @Override
    public void update(String weather) {
        System.out.println("Temperature plate: the weather is " + weather);
    }
}
