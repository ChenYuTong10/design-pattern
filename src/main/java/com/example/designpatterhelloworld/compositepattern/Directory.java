package com.example.designpatterhelloworld.compositepattern;

import java.util.ArrayList;
import java.util.List;

// Composite
public class Directory extends Component {
    private final List<Component> children;

    public Directory(String name) {
        super(name);
        children = new ArrayList<>();
    }

    @Override
    public void add(Component component) {
        children.add(component);
    }

    @Override
    public void remove(Component component) {
        children.remove(component);
    }

    @Override
    public void display() {
        System.out.println("Directory: " + name);
        for (Component component : children) {
            if (component instanceof Directory) {
                System.out.print(component.name);
            } else {
                component.display();
            }
            System.out.print(" ");
        }
        System.out.println();
    }
}
