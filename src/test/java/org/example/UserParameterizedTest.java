package org.example;

import io.restassured.response.Response;
import org.example.dto.UserRequest;
import org.example.pages.AdminUsersPage;
import org.example.steps.UserSteps;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.MethodSource;

import java.util.stream.Stream;

import static org.assertj.core.api.Assertions.assertThat;

public class UserParameterizedTest extends BaseTest {
    private static final UserSteps userSteps = new UserSteps();

    @DisplayName("Создание пользователя")
    @ParameterizedTest
    @MethodSource("users")
    void userCreationCases(UserRequest user) {
        String userId = null;

        try {
            Response createResponse = apiClient.createUser(user);
            if ("invalid-email".equals(user.getEmail())) {
                assertThat(createResponse.statusCode())
                    .as("Пользователь с невалидным email не должен создаваться")
                    .isEqualTo(400);
            } else {
                assertThat(createResponse.statusCode())
                    .as("Валидный пользователь должен успешно создаваться")
                    .isEqualTo(201);

                userId = createResponse.jsonPath().getString("id");

                AdminUsersPage adminUsersPage = new AdminUsersPage(driver, System.getProperty("baseUrl", "http://localhost:8080"));

                adminUsersPage.open();
                assertThat(adminUsersPage.isUserDisplayed(user.getUsername()))
                    .as("Созданный пользователь должен отображаться на странице админа")
                    .isTrue();

                apiClient.deleteUser(userId);
                adminUsersPage.refresh();

                assertThat(adminUsersPage.isUserNotDisplayed(user.getUsername()))
                    .as("Удаленный пользователь должен исчезнуть со страницы админа")
                    .isTrue();
            }
        } finally {
            if (userId != null) {
                apiClient.deleteUser(userId);
            }
        }
    }

    static Stream<UserRequest> users() {
        String date = String.valueOf(System.currentTimeMillis());

        return Stream.of(
            userSteps.validUser("valid_user_" + date),
            userSteps.userWithInvalidEmail("invalid_email_user_" + date)
        );
    }
}
