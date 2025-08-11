package com.example.designpatterhelloworld.compositepattern;

// Leaf
public class File extends Component {
    public File(String name) {
        super(name);
    }

    public void display() {
        System.out.print(name);
    }
}
