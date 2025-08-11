package com.example.designpatterhelloworld.mementopattern;

import java.util.Stack;

// Caretaker
public class Caretaker {
    private final Stack<TextEditor.Memento> history = new Stack<>();

    public void save(TextEditor editor) {
        history.push(editor.save());
    }

    public void undo(TextEditor editor) {
        if (!history.isEmpty()) {
            editor.restore(history.pop());
        }
    }
}
