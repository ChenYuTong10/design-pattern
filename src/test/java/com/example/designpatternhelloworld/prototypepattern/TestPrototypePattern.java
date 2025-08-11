package com.example.designpatternhelloworld.prototypepattern;

import com.example.designpatterhelloworld.prototypepattern.UserProfile;
import com.example.designpatterhelloworld.prototypepattern.UserProfileService;
import org.junit.jupiter.api.Test;

public class TestPrototypePattern {
    @Test
    public void testPrototypePattern() {
        UserProfileService service = new UserProfileService();
        UserProfile profile = service.getUserProfile(1L);
        System.out.println("Profile: " + profile);
        System.out.println("Profile hashcode: " + profile.hashCode());

        UserProfile newProfile = service.getUserProfile(1L);
        System.out.println("New Profile: " + newProfile);
        System.out.println("New Profile hashcode: " + newProfile.hashCode());
    }
}
