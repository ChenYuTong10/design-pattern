package com.example.designpatterhelloworld.abstractfactorypattern.linux;

import com.example.designpatterhelloworld.abstractfactorypattern.Button;

public class LinuxButton implements Button {
    @Override
    public void render() {
        System.out.println("LinuxButton");
    }
}
