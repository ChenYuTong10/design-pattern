package com.example.designpatternhelloworld.nullobjectpattern;

import com.example.designpatterhelloworld.nullobjectpattern.AdminRole;
import com.example.designpatterhelloworld.nullobjectpattern.NullRole;
import com.example.designpatterhelloworld.nullobjectpattern.User;
import com.example.designpatterhelloworld.nullobjectpattern.UserRole;
import org.junit.jupiter.api.Test;

public class TestNullObjectPattern {
    @Test
    public void testNullObjectPattern() {
        User admin = new User(new AdminRole());
        admin.doAction();

        User user = new User(new UserRole());
        user.doAction();

        User nullUser = new User(new NullRole());
        nullUser.doAction();
    }
}
