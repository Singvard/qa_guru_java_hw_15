package tests;

import config.TestConfig;
import io.restassured.RestAssured;
import io.restassured.filter.log.RequestLoggingFilter;
import io.restassured.filter.log.ResponseLoggingFilter;
import net.datafaker.Faker;
import org.junit.jupiter.api.BeforeAll;

public abstract class BaseTest {
    private static boolean loggingEnabled;

    protected final Faker faker = new Faker();

    @BeforeAll
    public static void setup() {
        loggingEnabled = TestConfig.isLoggingEnabled();
        if (loggingEnabled) {
            RestAssured.filters(new RequestLoggingFilter(), new ResponseLoggingFilter());
        }
    }

    protected void enableLoggingForFailedTest() {
        if (!loggingEnabled) {
            RestAssured.filters(new RequestLoggingFilter(), new ResponseLoggingFilter());
        }
    }
}
