package org.example;

import io.restassured.response.Response;
import org.example.dto.UserRequest;
import org.example.pages.AdminUsersPage;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

public class UserTest extends BaseTest {

    @DisplayName("Пользователь создается и удаляется")
    @Test
    void userShouldBeCreatedAndDeleted() {
        String date = String.valueOf(System.currentTimeMillis());

        UserRequest user = UserRequest.builder()
            .username("user_" + date)
            .email("user_" + date + "@test.com")
            .firstName("Test")
            .lastName("User")
            .build();

        Response createResponse = apiClient.createUser(user);
        String userId = createResponse.jsonPath().getString("id");

        try {
            AdminUsersPage adminUsersPage = new AdminUsersPage(driver, System.getProperty("baseUrl", "http://localhost:8080"));

            adminUsersPage.open();
            assertThat(adminUsersPage.isUserDisplayed(user.getUsername()))
                .as("Пользователь должен отображаться на админ странице")
                .isTrue();

            apiClient.deleteUser(userId);
            adminUsersPage.refresh();

            assertThat(adminUsersPage.isUserNotDisplayed(user.getUsername()))
                .as("Пользователь должен исчезнуть со страницы после удаления")
                .isTrue();
        } finally {
            if (userId != null) {
                apiClient.deleteUser(userId);
            }
        }
    }
}
