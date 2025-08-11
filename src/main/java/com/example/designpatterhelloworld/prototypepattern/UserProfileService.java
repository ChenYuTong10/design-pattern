package com.example.designpatterhelloworld.prototypepattern;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

// Client
public class UserProfileService {
    private final Map<Long, UserProfile> cache = new ConcurrentHashMap<>();

    public UserProfile getUserProfile(Long id) {
        UserProfile profile = cache.get(id);
        if (profile != null) {
            return profile.clone();
        }
        // fetch data from database...
        UserProfile newProfile = new UserProfile();
        newProfile.setId(id);
        newProfile.setName("fake name");
        newProfile.setEmail("fake email");
        cache.put(id, newProfile);
        return newProfile.clone();
    }
}
