package com.example.designpatternhelloworld.compositepattern;

import com.example.designpatterhelloworld.compositepattern.Directory;
import com.example.designpatterhelloworld.compositepattern.File;
import org.junit.jupiter.api.Test;

public class TestCompositePattern {
    @Test
    public void testCompositePattern() {
        Directory etcDirectory = new Directory("etc");
        File file =  new File("unnecessary");
        Directory nginxDirectory = new Directory("/etc/nginx");
        Directory mysqlDirectory = new Directory("/etc/mysql");
        etcDirectory.add(file);
        etcDirectory.add(nginxDirectory);
        etcDirectory.add(mysqlDirectory);

        File textFile = new File("abc.txt");
        File execFile = new File("install.sh");
        nginxDirectory.add(textFile);
        nginxDirectory.add(execFile);

        etcDirectory.display();
        nginxDirectory.display();
    }
}
