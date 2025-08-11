package com.example.designpatterhelloworld.abstractfactorypattern.windows;

import com.example.designpatterhelloworld.abstractfactorypattern.Button;
import com.example.designpatterhelloworld.abstractfactorypattern.GUIFactory;
import com.example.designpatterhelloworld.abstractfactorypattern.TextField;

public class WindowsGUIFactory implements GUIFactory {
    @Override
    public Button createButton() {
        return new WindowsButton();
    }

    @Override
    public TextField createTextField() {
        return new WindowsTextField();
    }
}
