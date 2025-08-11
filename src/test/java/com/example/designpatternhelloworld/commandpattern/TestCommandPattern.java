package com.example.designpatternhelloworld.commandpattern;

import com.example.designpatterhelloworld.commandpattern.CommandManager;
import com.example.designpatterhelloworld.commandpattern.InsertCommand;
import com.example.designpatterhelloworld.commandpattern.TextEditor;
import org.junit.jupiter.api.Test;

// Client
public class TestCommandPattern {
    @Test
    public void testCommandPattern(){
        TextEditor editor = new TextEditor();
        CommandManager manager = new CommandManager();
        manager.executeCommand(new InsertCommand(editor, "Hello"));
        manager.executeCommand(new InsertCommand(editor, "World"));
        System.out.println("Current text in editor: " + editor.getText());
        manager.undo();
        System.out.println("First undo: " + editor.getText());
        manager.undo();
        System.out.println("Second undo: " + editor.getText());
    }

    @Test
    public void testStringBuilder() {
        StringBuilder sb = new StringBuilder();
        sb.append("Hello World");
        int length = 3;
        int startIndex = sb.length() - length;
        sb.delete(startIndex, sb.length());
        System.out.println(sb);
    }
}
