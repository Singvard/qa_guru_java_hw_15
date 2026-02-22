package api;

import io.restassured.RestAssured;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

import java.util.Map;

public class AuthApiClient extends ApiClient {

    public AuthApiClient(RequestSpecification requestSpec) {
        super(requestSpec);
    }

    public Response register(Map<String, String> credentials) {
        return RestAssured.given(requestSpec)
                .body(credentials)
                .when()
                .post("/register")
                .then()
                .extract()
                .response();
    }

    public Response login(Map<String, String> credentials) {
        return RestAssured.given(requestSpec)
                .body(credentials)
                .when()
                .post("/login")
                .then()
                .extract()
                .response();
    }
}
