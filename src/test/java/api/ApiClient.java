package api;

import config.TestConfig;
import io.restassured.RestAssured;
import io.restassured.builder.RequestSpecBuilder;
import io.restassured.http.ContentType;
import io.restassured.specification.RequestSpecification;

import java.util.Map;
import java.util.Objects;

public abstract class ApiClient {
    protected final RequestSpecification requestSpec;
    private final String service;

    public ApiClient(String service) {
        this.service = service;
        this.requestSpec = buildSpec();
    }

    public ApiClient() {
        this("reqres");
    }

    protected RequestSpecification given() {
        return RestAssured.given(requestSpec);
    }

    private RequestSpecification buildSpec() {
        final var userAgent = TestConfig.getUserAgent(service);
        final var apiKey = TestConfig.getApiKey(service);
        var headers = Map.of(
                "User-Agent", userAgent,
                "Accept", "application/json"
        );
        if (Objects.nonNull(apiKey) && !apiKey.isBlank()) {
            headers = Map.of(
                    "User-Agent", userAgent,
                    "Accept", "application/json",
                    "x-api-key", apiKey
            );
        }
        return new RequestSpecBuilder()
                .setBaseUri(TestConfig.getBaseUrl(service))
                .setBasePath(TestConfig.getApiBasePath(service))
                .setContentType(ContentType.JSON)
                .addHeaders(headers)
                .build();
    }
}
