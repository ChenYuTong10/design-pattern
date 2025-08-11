package com.example.designpatternhelloworld.decoratorpattern;

import com.example.designpatterhelloworld.decoratorpattern.InstantCoffee;
import com.example.designpatterhelloworld.decoratorpattern.MilkCoffee;
import com.example.designpatterhelloworld.decoratorpattern.SugarCoffee;
import org.junit.jupiter.api.Test;

import java.io.*;

public class TestDecorationPattern {
    @Test
    public void testDecorationPattern() {
        InstantCoffee coffee = new InstantCoffee();
        MilkCoffee milkCoffee = new MilkCoffee(coffee);
        SugarCoffee sugarCoffee = new SugarCoffee(coffee);

        System.out.println(milkCoffee.getDescription());
        System.out.println(milkCoffee.getPrice());

        System.out.println(sugarCoffee.getDescription());
        System.out.println(sugarCoffee.getPrice());
    }

    @Test
    public void testJavaIO() throws IOException {
        BufferedReader reader = new BufferedReader(new FileReader("/path/to/file"));
        String line;
        while ((line = reader.readLine()) != null) {
            System.out.println(line);
        }
        reader.close();
    }
}
