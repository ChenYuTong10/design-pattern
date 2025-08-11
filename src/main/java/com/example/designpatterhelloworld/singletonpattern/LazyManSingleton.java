package com.example.designpatterhelloworld.singletonpattern;

public class LazyManSingleton {
    private static LazyManSingleton instance;

    private LazyManSingleton() {}

    public static LazyManSingleton getInstance(String name) {
        if (instance == null) {
            instance = new LazyManSingleton();
        }
        return instance;
    }
}
