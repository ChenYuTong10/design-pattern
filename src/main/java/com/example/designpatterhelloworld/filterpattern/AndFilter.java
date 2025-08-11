package com.example.designpatterhelloworld.filterpattern;

import java.util.Arrays;
import java.util.List;

// AndFilter/OrFilter
public class AndFilter implements Filter {
    private final List<Filter> filters;

    public AndFilter(Filter... filters) {
        this.filters = Arrays.asList(filters);
    }

    @Override
    public List<User> doFilter(List<User> users) {
        return filters.stream().reduce(users, (result, filter) -> filter.doFilter(result), (result1, result2) -> result2);
    }
}
