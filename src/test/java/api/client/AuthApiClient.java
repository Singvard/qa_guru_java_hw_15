package api.client;

import config.Service;
import io.restassured.response.Response;

import java.util.Map;

public class AuthApiClient extends ApiClient {

    public AuthApiClient() {
        super(Service.REQRES);
    }

    public Response register(Map<String, String> credentials) {
        return given()
                .body(credentials)
                .when()
                .post("/register")
                .then()
                .extract()
                .response();
    }

    public Response login(Map<String, String> credentials) {
        return given()
                .body(credentials)
                .when()
                .post("/login")
                .then()
                .extract()
                .response();
    }
}
