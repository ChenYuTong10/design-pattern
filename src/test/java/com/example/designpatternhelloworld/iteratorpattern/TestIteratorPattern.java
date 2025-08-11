package com.example.designpatternhelloworld.iteratorpattern;

import com.example.designpatterhelloworld.iteratorpattern.BookCollection;
import com.example.designpatterhelloworld.iteratorpattern.Iterator;
import org.junit.jupiter.api.Test;

public class TestIteratorPattern {
    @Test
    public void testIteratorPattern() {
        BookCollection bookCollection = new BookCollection();
        bookCollection.add("Java Programming");
        bookCollection.add("Design Patterns");
        bookCollection.add("Clean Code");

        Iterator iterator = bookCollection.iterator();
        while (iterator.hasNext()) {
            System.out.println(iterator.next());
        }
    }
}
