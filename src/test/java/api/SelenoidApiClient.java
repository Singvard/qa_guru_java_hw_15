package api;

import io.restassured.response.Response;

public class SelenoidApiClient extends ApiClient {

    public SelenoidApiClient() {
        super("selenoid");
    }

    public Response status() {
        return given()
                .when()
                .get("/status")
                .then()
                .extract()
                .response();
    }

    public Response events() {
        return given()
                .when()
                .get("/events")
                .then()
                .extract()
                .response();
    }
}
