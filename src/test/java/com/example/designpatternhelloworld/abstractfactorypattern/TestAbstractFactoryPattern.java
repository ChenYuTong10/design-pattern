package com.example.designpatternhelloworld.abstractfactorypattern;

import com.example.designpatterhelloworld.abstractfactorypattern.Application;
import com.example.designpatterhelloworld.abstractfactorypattern.linux.LinuxGUIFactory;
import com.example.designpatterhelloworld.abstractfactorypattern.windows.WindowsGUIFactory;
import org.junit.jupiter.api.Test;

public class TestAbstractFactoryPattern {
    @Test
    public void testAbstractFactoryPattern() {
        Application windows = new Application(new WindowsGUIFactory());
        windows.renderUI();

        Application linux = new Application(new LinuxGUIFactory());
        linux.renderUI();
    }
}
