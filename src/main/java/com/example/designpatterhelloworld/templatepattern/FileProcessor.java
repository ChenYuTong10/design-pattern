package com.example.designpatterhelloworld.templatepattern;

// AbstractClass
public abstract class FileProcessor {
    private final String fileName;

    public FileProcessor(String fileName) {
        this.fileName = fileName;
    }

    // Template method
    // The keyword final is required to prevent it from being overridden by subclasses.
    public final void process() {
        open();
        read();
        close();
    }

    private void open() {
        System.out.println("Open file " + fileName);
    }

    private void close() {
        System.out.println("Close file " + fileName);
    }

    protected abstract void read();
}
