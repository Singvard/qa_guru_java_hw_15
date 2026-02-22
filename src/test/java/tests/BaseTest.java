package tests;

import config.TestConfig;
import io.restassured.RestAssured;
import io.restassured.builder.RequestSpecBuilder;
import io.restassured.filter.log.RequestLoggingFilter;
import io.restassured.filter.log.ResponseLoggingFilter;
import io.restassured.http.ContentType;
import io.restassured.specification.RequestSpecification;
import net.datafaker.Faker;
import org.junit.jupiter.api.BeforeAll;

import java.util.HashMap;
import java.util.Map;

public abstract class BaseTest {
    private static boolean loggingEnabled;
    protected static RequestSpecification requestSpec;

    protected final Faker faker = new Faker();

    @BeforeAll
    public static void setup() {
        RestAssured.baseURI = TestConfig.getBaseUrl();
        RestAssured.basePath = TestConfig.getApiBasePath();
        loggingEnabled = TestConfig.isLoggingEnabled();

        Map<String, String> headers = new HashMap<>();
        headers.put("User-Agent", TestConfig.getUserAgent()); // Рекомендуемый User-Agent из блога
        headers.put("Accept", "application/json");
        headers.put("x-api-key", TestConfig.getApiKey());

        requestSpec = new RequestSpecBuilder()
                .setContentType(ContentType.JSON)
                .setBaseUri(TestConfig.getBaseUrl())
                .setBasePath(TestConfig.getApiBasePath())
                .addHeaders(headers)
                .build();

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
