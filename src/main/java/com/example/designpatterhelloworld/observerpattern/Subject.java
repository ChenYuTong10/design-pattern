package com.example.designpatterhelloworld.observerpattern;

// Subject
public interface Subject {
    public void attach(Endpoint endpoint);

    public void detach(Endpoint endpoint);

    public void notifyObservers(String weather);
}
