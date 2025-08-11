package com.example.designpatterhelloworld.filterpattern;

import java.util.List;

// Filter
public interface Filter {
    List<User> doFilter(List<User> users);
}
