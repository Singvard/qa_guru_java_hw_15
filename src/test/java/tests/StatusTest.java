package tests;

import api.client.SelenoidApiClient;
import models.SelenoidWdStatus;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import utils.ResponseAssertions;

class StatusTest extends BaseTest {

    private SelenoidApiClient apiClient;

    @Test
    @DisplayName("Тест статуса инстанса без авторизации")
    void testNoAuthRequest() {
        // Arrange
        enableLoggingForFailedTest();
        apiClient = SelenoidApiClient.withNoAuth();
        // Act
        final var response = apiClient.status();
        // Assert
        ResponseAssertions.assertStatusCodeIs401(response);
        ResponseAssertions.assertResponseTimeIsLess(response, 2000);
        ResponseAssertions.assertAuthHeaderContains(response, "Basic");
        ResponseAssertions.assertContentTypeEquals(response, "text/html");
    }

    @Test
    @DisplayName("Тест статуса инстанса с авторизацией и невалидными кредами")
    void testBasicAuthWithInvalidSecrets() {
        // Arrange
        enableLoggingForFailedTest();
        final var username = faker.credentials().username();
        final var password = faker.credentials().password();
        apiClient = SelenoidApiClient.withBasicAuthAndCustomSecrets(username, password);
        // Act
        var response = apiClient.status();
        // Assert
        ResponseAssertions.assertStatusCodeIs401(response);
        ResponseAssertions.assertResponseTimeIsLess(response, 2000);
        ResponseAssertions.assertAuthHeaderContains(response, "Basic");
        ResponseAssertions.assertContentTypeEquals(response, "text/html");
    }

    @Test
    @DisplayName("Тест статуса инстанса с авторизацией и валидными кредами")
    void testBasicAuthWithValidSecrets() {
        // Arrange
        enableLoggingForFailedTest();
        apiClient = SelenoidApiClient.withBasicAuthAndDefaultSecrets();
                // Act
        final var response = apiClient.status();
        // Assert
        ResponseAssertions.assertStatusCodeIs200(response);
        ResponseAssertions.assertResponseTimeIsLess(response, 2000);
        ResponseAssertions.assertContentTypeEquals(response, "application/json");
        ResponseAssertions.assertResponseSchema(response, "selenoid/wd_status_success_schema.json");
        final var value = response.as(SelenoidWdStatus.class).value();
        value.assertMessageEquals("Selenoid 1.11.3 built at 2024-05-25_12:34:40PM");
        value.assertReadyIsTrue();
    }
}
