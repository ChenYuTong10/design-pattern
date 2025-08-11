package com.example.designpatterhelloworld.filterpattern;

import java.util.List;

// ConcreteFilter
public class MaleFilter implements Filter {
    @Override
    public List<User> doFilter(List<User> users) {
        return users.stream()
                .filter(u -> "male".equalsIgnoreCase(u.getGender()))
                .toList();
    }
}
