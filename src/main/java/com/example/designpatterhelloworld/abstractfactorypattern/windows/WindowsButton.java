package com.example.designpatterhelloworld.abstractfactorypattern.windows;

import com.example.designpatterhelloworld.abstractfactorypattern.Button;

public class WindowsButton implements Button {
    @Override
    public void render() {
        System.out.println("WindowsButton");
    }
}
