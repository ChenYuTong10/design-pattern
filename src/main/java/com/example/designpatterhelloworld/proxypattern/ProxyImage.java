package com.example.designpatterhelloworld.proxypattern;

// Proxy
public class ProxyImage implements Image {
    private final String fileName;

    private RealImage realImage;

    public ProxyImage(String fileName) {
        this.fileName = fileName;
    }

    @Override
    public void display() {
        System.out.println("Accessing image by proxy...");
        if (realImage == null) {
            // lazy loading
            realImage = new RealImage(fileName);
        }
        realImage.display();
    }
}
