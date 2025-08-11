package com.example.designpatternhelloworld.proxypattern;

import com.example.designpatterhelloworld.proxypattern.ProxyImage;
import org.junit.jupiter.api.Test;

public class TestProxyPattern {
    @Test
    public void testProxyPattern(){
        ProxyImage image = new ProxyImage("/path/to/image.jpg");
        System.out.println("First to display image: ");
        image.display();
        System.out.println("Second to display image: ");
        image.display();
    }
}
