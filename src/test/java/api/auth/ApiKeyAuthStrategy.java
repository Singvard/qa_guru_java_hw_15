package api.auth;

import io.restassured.specification.RequestSpecification;

public class ApiKeyAuthStrategy implements AuthStrategy {

    private final String apiKey;

    public ApiKeyAuthStrategy(String apiKey) {
        this.apiKey = apiKey;
    }

    @Override
    public RequestSpecification apply(RequestSpecification requestSpecification) {
        return requestSpecification.header("x-api-key", apiKey);
    }

    @Override
    public AuthType authType() {
        return AuthType.API_KEY;
    }
}
