package com.example.designpatterhelloworld.singletonpattern;

public class HungryManSingleton {
    private static final HungryManSingleton instance = new HungryManSingleton();

    private HungryManSingleton() {}

    public static HungryManSingleton getInstance() {
        return instance;
    }
}
