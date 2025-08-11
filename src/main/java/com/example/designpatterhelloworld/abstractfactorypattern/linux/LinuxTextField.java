package com.example.designpatterhelloworld.abstractfactorypattern.linux;

import com.example.designpatterhelloworld.abstractfactorypattern.TextField;

public class LinuxTextField implements TextField {
    @Override
    public void render() {
        System.out.println("LinuxTextField");
    }
}
