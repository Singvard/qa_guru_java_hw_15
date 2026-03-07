package api.auth;

import io.restassured.specification.RequestSpecification;

public class NoAuthStrategy implements AuthStrategy {

    @Override
    public RequestSpecification apply(RequestSpecification requestSpecification) {
        return requestSpecification;
    }

    @Override
    public AuthType authType() {
        return AuthType.NO_AUTH;
    }
}
