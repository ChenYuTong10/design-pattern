package com.example.designpatternhelloworld.factorypattern;

import com.example.designpatterhelloworld.factorypattern.ShapeFactory;
import org.junit.jupiter.api.Test;

public class TestFactoryPattern {
    @Test
    public void testFactoryPattern() {
        ShapeFactory factory = new ShapeFactory();
        factory.getShape("Circle").draw();
        factory.getShape("Square").draw();
        factory.getShape("Rectangle").draw();
    }
}
