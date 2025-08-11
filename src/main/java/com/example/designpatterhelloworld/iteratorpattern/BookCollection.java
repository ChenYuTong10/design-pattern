package com.example.designpatterhelloworld.iteratorpattern;

import java.util.ArrayList;
import java.util.List;

// ConcreteAggregate
public class BookCollection implements Aggregate {
    private final List<String> books = new ArrayList<>();

    public void add(String book) {
        books.add(book);
    }

    public String get(int index) {
        return books.get(index);
    }

    public int size() {
        return books.size();
    }

    @Override
    public Iterator iterator() {
        return new BookIterator(this);
    }
}
