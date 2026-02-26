package api;

import config.TestConfig;
import io.restassured.RestAssured;
import io.restassured.builder.RequestSpecBuilder;
import io.restassured.http.ContentType;
import io.restassured.specification.RequestSpecification;

import java.util.Map;

public abstract class ApiClient {
    protected final RequestSpecification requestSpec;

    public ApiClient() {
        this.requestSpec = buildSpec();
    }

    protected RequestSpecification given() {
        return RestAssured.given(requestSpec);
    }

    private RequestSpecification buildSpec() {
        var headers = Map.of(
                "User-Agent", TestConfig.getUserAgent(),
                "Accept", "application/json",
                "x-api-key", TestConfig.getApiKey()
        );
        return new RequestSpecBuilder()
                .setBaseUri(TestConfig.getBaseUrl())
                .setBasePath(TestConfig.getApiBasePath())
                .setContentType(ContentType.JSON)
                .addHeaders(headers)
                .build();
    }
}
