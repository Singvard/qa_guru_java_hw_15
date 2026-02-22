package tests;

import api.AuthApiClient;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import utils.ResponseAssertions;

import java.util.Map;

class AuthTest extends BaseTest {
    private static final String EXPECTED_ERROR_MESSAGE = "Missing password";

    private AuthApiClient authApi;

    @BeforeEach
    void setApiClient() {
        authApi = new AuthApiClient(requestSpec);
    }

    @Test
    @DisplayName("Успешная регистрация")
    void testRegisterSuccessful() {
        // Arrange
        final var email = "eve.holt@reqres.in";
        final var password = faker.credentials().password();
        final var requestBody = Map.of(
                "email", email,
                "password", password
        );
        // Act
        var response = authApi.register(requestBody);
        // Arrange
        ResponseAssertions.assertStatusCodeIs200(response);
        ResponseAssertions.assertJsonFieldEquals(response, "id", 4);
        ResponseAssertions.assertJsonFieldIsNotNull(response, "token");
    }

    @Test
    @DisplayName("Неуспешная регистрация")
    void testRegisterUnsuccessful() {
        // Arrange
        final var email = faker.internet().safeEmailAddress();
        final var requestBody = Map.of(
                "email", email
        );
        // Act
        var response = authApi.register(requestBody);
        // Arrange
        ResponseAssertions.assertStatusCodeIs400(response);
        ResponseAssertions.assertJsonFieldEquals(response, "error", EXPECTED_ERROR_MESSAGE);
    }

    @Test
    @DisplayName("Успешный вход")
    void testLoginSuccessful() {
        // Arrange
        final var email = "eve.holt@reqres.in";
        final var password = faker.credentials().password();
        final var requestBody = Map.of(
                "email", email,
                "password", password
        );
        final var expectedToken = "QpwL5tke4Pnpja7X4";
        // Act
        var response = authApi.login(requestBody);
        // Arrange
        ResponseAssertions.assertStatusCodeIs200(response);
        ResponseAssertions.assertJsonFieldEquals(response, "token", expectedToken);
    }

    @Test
    @DisplayName("Неуспешный вход")
    void testLoginUnsuccessful() {
        // Arrange
        final var email = faker.internet().safeEmailAddress();
        final var requestBody = Map.of(
                "email", email
        );
        // Act
        var response = authApi.login(requestBody);
        // Arrange
        ResponseAssertions.assertStatusCodeIs400(response);
        ResponseAssertions.assertJsonFieldEquals(response, "error", EXPECTED_ERROR_MESSAGE);
    }
}
