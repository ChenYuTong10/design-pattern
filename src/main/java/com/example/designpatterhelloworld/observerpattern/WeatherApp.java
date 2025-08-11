package com.example.designpatterhelloworld.observerpattern;

// // ConcreteObserver
public class WeatherApp implements Endpoint {
    @Override
    public void update(String weather) {
        System.out.println("Weather app: the weather is " + weather);
    }
}
