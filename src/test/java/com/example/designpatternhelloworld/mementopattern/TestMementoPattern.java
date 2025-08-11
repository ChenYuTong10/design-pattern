package com.example.designpatternhelloworld.mementopattern;

import com.example.designpatterhelloworld.mementopattern.Caretaker;
import com.example.designpatterhelloworld.mementopattern.TextEditor;
import org.junit.jupiter.api.Test;

public class TestMementoPattern {
    @Test
    public void testMementoPattern() {
        TextEditor editor = new TextEditor();
        Caretaker caretaker = new Caretaker();

        editor.append("foo");
        caretaker.save(editor);

        editor.append("bar");
        caretaker.save(editor);

        editor.append("baz");
        System.out.println("Current text: " + editor.getText());

        caretaker.undo(editor);
        System.out.println("Current text after first undo: " + editor.getText());

        caretaker.undo(editor);
        System.out.println("Current text after second undo: " + editor.getText());
    }
}
