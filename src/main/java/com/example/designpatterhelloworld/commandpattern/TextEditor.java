package com.example.designpatterhelloworld.commandpattern;

// Receiver
public class TextEditor {
    private final StringBuilder sb = new StringBuilder();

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
}
