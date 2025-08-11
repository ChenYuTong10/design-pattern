package com.example.designpatternhelloworld.filterpattern;

import com.example.designpatterhelloworld.filterpattern.AdultFilter;
import com.example.designpatterhelloworld.filterpattern.AndFilter;
import com.example.designpatterhelloworld.filterpattern.MaleFilter;
import com.example.designpatterhelloworld.filterpattern.User;
import org.junit.jupiter.api.Test;

import java.util.Arrays;
import java.util.List;

public class TestFilterPattern {
    @Test
    public void testFilterPattern() {
        List<User> users = Arrays.asList(
                new User("Tom", "male", 20),
                new User("Jerry", "male", 16),
                new User("Lucy", "female", 22)
        );
        AndFilter andFilter = new AndFilter(new MaleFilter(), new AdultFilter());
        List<User> result = andFilter.doFilter(users);
        System.out.println("The male adult user: " + result);
    }
}
