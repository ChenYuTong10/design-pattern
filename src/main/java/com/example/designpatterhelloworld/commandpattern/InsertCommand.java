package com.example.designpatterhelloworld.commandpattern;

// ConcreteCommand
public class InsertCommand implements Command {
    private final TextEditor editor;
    private final String text;

    public InsertCommand(TextEditor editor, String text) {
        this.editor = editor;
        this.text = text;
    }

    @Override
    public void exec() {
        editor.append(text);
    }

    @Override
    public void undo() {
        editor.delete(text.length());
    }
}
