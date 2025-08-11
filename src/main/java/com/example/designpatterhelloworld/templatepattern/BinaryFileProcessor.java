package com.example.designpatterhelloworld.templatepattern;

// ConcreteClass
public class BinaryFileProcessor extends FileProcessor {
    public BinaryFileProcessor(String fileName) {
        super(fileName);
    }

    @Override
    protected void read() {
        System.out.println("Read binary file byte by byte.");
    }
}
