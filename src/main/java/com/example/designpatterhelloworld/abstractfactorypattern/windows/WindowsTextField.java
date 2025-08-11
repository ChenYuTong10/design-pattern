package com.example.designpatterhelloworld.abstractfactorypattern.windows;

import com.example.designpatterhelloworld.abstractfactorypattern.TextField;

public class WindowsTextField implements TextField {
    @Override
    public void render() {
        System.out.println("WindowsTextField");
    }
}
