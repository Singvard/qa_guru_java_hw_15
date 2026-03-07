package api.auth;

import io.restassured.specification.RequestSpecification;

public class BasicAuthStrategy implements AuthStrategy {

    private final Secrets secrets;

    public BasicAuthStrategy(Secrets secrets) {
        this.secrets = secrets;
    }

    @Override
    public RequestSpecification apply(RequestSpecification requestSpecification) {
        return requestSpecification.auth()
                .preemptive()
                .basic(secrets.username(), secrets.password());
    }

    @Override
    public AuthType authType() {
        return AuthType.BASIC_AUTH;
    }
}
