package com.example.designpatterhelloworld.iteratorpattern;

// ConcreteIterator
public class BookIterator implements Iterator {
    private final BookCollection bookCollection;
    private int position = 0;

    public BookIterator(BookCollection bookCollection) {
        this.bookCollection = bookCollection;
    }

    @Override
    public boolean hasNext() {
        return position < bookCollection.size();
    }

    @Override
    public Object next() {
        if (this.hasNext()) {
            return bookCollection.get(position++);
        }
        return null;
    }
}
