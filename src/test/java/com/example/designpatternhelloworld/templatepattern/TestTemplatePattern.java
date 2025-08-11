package com.example.designpatternhelloworld.templatepattern;

import com.example.designpatterhelloworld.templatepattern.BinaryFileProcessor;
import com.example.designpatterhelloworld.templatepattern.TextFileProcessor;
import org.junit.jupiter.api.Test;

public class TestTemplatePattern {
    @Test
    public void testTemplatePattern(){
        TextFileProcessor textFileProcessor = new TextFileProcessor("abc.txt");
        textFileProcessor.process();

        BinaryFileProcessor binaryFileProcessor = new BinaryFileProcessor("install.exe");
        binaryFileProcessor.process();
    }
}
