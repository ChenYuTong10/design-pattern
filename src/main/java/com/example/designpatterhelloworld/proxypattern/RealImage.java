package com.example.designpatterhelloworld.proxypattern;

// RealSubject
public class RealImage implements Image {
    private final String fileName;

    public RealImage(String fileName) {
        this.fileName = fileName;
        loadFromDisk();
    }

    /**
     * loadFromDisk is simulated here and consumes a lot of resources.
     */
    private void loadFromDisk() {
        System.out.println("Loading image from disk...");
        try {
            Thread.sleep(1000 * 3); // aka 3s
        } catch (InterruptedException ignored) {}
    }

    @Override
    public void display() {
        System.out.println("Displaying image: " + fileName);
    }
}
