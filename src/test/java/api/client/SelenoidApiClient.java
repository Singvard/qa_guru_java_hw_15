package api.client;

import api.auth.AuthStrategy;
import api.auth.BasicAuthStrategy;
import api.auth.NoAuthStrategy;
import api.auth.Secrets;
import config.Service;
import io.restassured.response.Response;

public class SelenoidApiClient extends ApiClient {

    private SelenoidApiClient(AuthStrategy authStrategy) {
        super(Service.SELENOID, authStrategy);
    }

    private SelenoidApiClient(Service service) {
        super(service);
    }

    public static SelenoidApiClient withNoAuth() {
        return new SelenoidApiClient(new NoAuthStrategy());
    }

    public static SelenoidApiClient withBasicAuthAndDefaultSecrets() {
        return new SelenoidApiClient(Service.SELENOID);
    }

    public static SelenoidApiClient withBasicAuthAndCustomSecrets(String username, String password) {
        return new SelenoidApiClient(new BasicAuthStrategy(new Secrets(username, password)));
    }

    public Response status() {
        return given()
                .when()
                .get("/status")
                .then()
                .extract()
                .response();
    }

}
