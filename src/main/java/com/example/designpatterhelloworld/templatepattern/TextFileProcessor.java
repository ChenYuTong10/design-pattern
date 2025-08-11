package com.example.designpatterhelloworld.templatepattern;

// ConcreteClass
public class TextFileProcessor extends FileProcessor {
    public TextFileProcessor(String fileName) {
        super(fileName);
    }

    @Override
    protected void read() {
        System.out.println("Read text file character by character.");
    }
}
