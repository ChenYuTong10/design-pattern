package com.example.designpatternhelloworld.mediatorpattern;

import com.example.designpatterhelloworld.mediatorpattern.ChatRoom;
import com.example.designpatterhelloworld.mediatorpattern.User;
import org.junit.jupiter.api.Test;

public class TestMediatorPattern {
    @Test
    public void testMediatorPattern() {
        ChatRoom chatRoom = new ChatRoom();

        User alice = new User("Alice", chatRoom);
        User bob = new User("Bob", chatRoom);
        User charlie = new User("Charlie", chatRoom);

        chatRoom.addUser(alice);
        chatRoom.addUser(bob);
        chatRoom.addUser(charlie);

        alice.send("hello everyone!");
        bob.send("hello alice!");
    }
}
