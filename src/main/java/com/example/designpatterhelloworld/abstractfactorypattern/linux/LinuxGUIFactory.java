package com.example.designpatterhelloworld.abstractfactorypattern.linux;

import com.example.designpatterhelloworld.abstractfactorypattern.Button;
import com.example.designpatterhelloworld.abstractfactorypattern.GUIFactory;
import com.example.designpatterhelloworld.abstractfactorypattern.TextField;

public class LinuxGUIFactory implements GUIFactory {
    @Override
    public Button createButton() {
        return new LinuxButton();
    }

    @Override
    public TextField createTextField() {
        return new LinuxTextField();
    }
}
