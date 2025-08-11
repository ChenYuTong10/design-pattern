package com.example.designpatternhelloworld.builderpatter;

import com.example.designpatterhelloworld.builderpattern.Computer;
import org.junit.jupiter.api.Test;

public class TestBuilderPattern {
    @Test
    public void testBuilderPattern() {
        Computer computer = new Computer.Builder()
                .setCPU("Intel i9")
                .setGPU("NVIDIA RTX 4090")
                .setRAM("32GB")
                .setDISK("1TB SSD")
                .build();
        System.out.println(computer);
    }
}
