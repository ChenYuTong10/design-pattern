package com.example.designpatternhelloworld.facadepattern;

import com.example.designpatterhelloworld.facadepattern.ComputerFacade;
import org.junit.jupiter.api.Test;

// Client
public class TestFacadePattern {
    @Test
    public void testFacadePattern() {
        ComputerFacade facade = new ComputerFacade();
        facade.start();
    }
}
