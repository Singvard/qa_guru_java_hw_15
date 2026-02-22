package api;

import io.restassured.specification.RequestSpecification;

public abstract class ApiClient {
    protected final RequestSpecification requestSpec;

    public ApiClient(RequestSpecification requestSpec) {
        this.requestSpec = requestSpec;
    }
}
