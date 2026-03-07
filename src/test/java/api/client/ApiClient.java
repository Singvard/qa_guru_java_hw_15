package api.client;

import api.auth.AuthStrategy;
import api.auth.AuthStrategyFactory;
import config.Service;
import config.TestConfig;
import io.restassured.RestAssured;
import io.restassured.builder.RequestSpecBuilder;
import io.restassured.http.ContentType;
import io.restassured.specification.RequestSpecification;

public abstract class ApiClient {
    protected final RequestSpecification requestSpec;
    protected final AuthStrategy authStrategy;
    private final Service service;

    public ApiClient(Service service, AuthStrategy authStrategy) {
        this.service = service;
        this.requestSpec = buildSpec();
        this.authStrategy = authStrategy;
    }

    public ApiClient(Service service) {
        this(service, AuthStrategyFactory.createFor(service));
    }

    protected RequestSpecification given() {
        return RestAssured.given(authStrategy.apply(requestSpec));
    }

    private RequestSpecification buildSpec() {
        return new RequestSpecBuilder()
                .setBaseUri(TestConfig.getBaseUrl(service))
                .setBasePath(TestConfig.getApiBasePath(service))
                .setContentType(ContentType.JSON)
                .addHeader("User-Agent", TestConfig.getUserAgent(service))
                .addHeader("Accept", "application/json")
                .build();
    }
}
