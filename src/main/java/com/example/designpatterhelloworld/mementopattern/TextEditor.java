package com.example.designpatterhelloworld.mementopattern;

// Originator
public class TextEditor {
    private StringBuilder sb = new StringBuilder();

    public void append(String text) {
        sb.append(text);
    }

    public void delete(int length) {
        int startIndex = sb.length() - length;
        if (startIndex >= 0) {
            sb.delete(startIndex, sb.length());
        } else {
            // clear all
            sb.setLength(0);
        }
    }

    public String getText() {
        return sb.toString();
    }

    public Memento save() {
        return new Memento(sb.toString());
    }

    public void restore(Memento memento) {
        sb = new StringBuilder(memento.getText());
    }

    // Memento
    public static class Memento {
        private final String text;

        public Memento(String text) {
            this.text = text;
        }

        public String getText() {
            return text;
        }
    }
}
