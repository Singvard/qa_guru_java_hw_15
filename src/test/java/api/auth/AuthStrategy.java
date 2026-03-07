package api.auth;

import io.restassured.specification.RequestSpecification;

public interface AuthStrategy {
    RequestSpecification apply(RequestSpecification requestSpecification);
    AuthType authType();
}
