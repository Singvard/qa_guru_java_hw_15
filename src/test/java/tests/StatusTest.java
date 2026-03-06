package tests;

import api.SelenoidApiClient;
import models.SelenoidStatus;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import utils.ResponseAssertions;

class StatusTest extends BaseTest {

    private SelenoidApiClient apiClient;

    @BeforeEach
    void setApiClient() {
        apiClient = new SelenoidApiClient();
    }

    @Test
    @DisplayName("Тест статуса")
    void test() {
        // Arrange
        enableLoggingForFailedTest();
        // Act
        var response = apiClient.status();
        var status = response.as(SelenoidStatus.class);
        // Assert
        ResponseAssertions.assertStatusCodeIs200(response);

        status.assertCountersConsistent();
        status.assertBrowsersPresent("chrome", "firefox", "opera");
        status.assertBrowserVersionPresent("chrome", "127.0", "128.0");
        status.assertBrowserVersionPresent("firefox", "124.0", "125.0");
        status.assertBrowserVersionPresent("opera", "108.0", "109.0");
    }

}
