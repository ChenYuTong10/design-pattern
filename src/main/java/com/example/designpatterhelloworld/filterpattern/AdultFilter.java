package com.example.designpatterhelloworld.filterpattern;

import java.util.List;

// ConcreteFilter
public class AdultFilter implements Filter {
    @Override
    public List<User> doFilter(List<User> users) {
        return users.stream()
                .filter(u -> u.getAge() >= 18)
                .toList();
    }
}
