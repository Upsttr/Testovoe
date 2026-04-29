package org.example.steps;

import org.example.dto.UserRequest;

public class UserSteps {

    public UserRequest validUser(String username) {
        return user(username, username + "@test.com");
    }

    public UserRequest userWithInvalidEmail(String username) {
        return user(username, "invalid-email");
    }

    private UserRequest user(String username, String email) {
        return UserRequest.builder()
            .username(username)
            .email(email)
            .firstName("Test")
            .lastName("User")
            .build();
    }
}
