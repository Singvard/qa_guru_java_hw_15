package utils;

import io.restassured.module.jsv.JsonSchemaValidator;
import io.restassured.response.Response;
import org.assertj.core.api.Assertions;

import java.net.HttpURLConnection;

public class ResponseAssertions {

    private ResponseAssertions() {
    }

    public static void assertStatusCodeIs200(Response response) {
        Assertions.assertThat(response.statusCode()).isEqualTo(HttpURLConnection.HTTP_OK);
    }

    public static void assertStatusCodeIs201(Response response) {
        Assertions.assertThat(response.statusCode()).isEqualTo(HttpURLConnection.HTTP_CREATED);
    }

    public static void assertStatusCodeIs204(Response response) {
        Assertions.assertThat(response.statusCode()).isEqualTo(HttpURLConnection.HTTP_NO_CONTENT);
    }

    public static void assertStatusCodeIs400(Response response) {
        Assertions.assertThat(response.statusCode()).isEqualTo(HttpURLConnection.HTTP_BAD_REQUEST);
    }

    public static void assertStatusCodeIs401(Response response) {
        Assertions.assertThat(response.statusCode()).isEqualTo(HttpURLConnection.HTTP_UNAUTHORIZED);
    }

    public static void assertStatusCodeIs404(Response response) {
        Assertions.assertThat(response.statusCode()).isEqualTo(HttpURLConnection.HTTP_NOT_FOUND);
    }

    public static void assertJsonFieldEquals(Response response, String fieldName, String expectedValue) {
        Assertions.assertThat(response.jsonPath().getString(fieldName)).isEqualTo(expectedValue);
    }

    public static void assertJsonFieldEquals(Response response, String fieldName, int expectedValue) {
        Assertions.assertThat(response.jsonPath().getInt(fieldName)).isEqualTo(expectedValue);
    }

    public static void assertJsonFieldIsNotNull(Response response, String fieldName) {
        Assertions.assertThat(response.jsonPath().getString(fieldName)).isNotNull();
    }

    public static void assertResponseTimeIsLess(Response response, long upperLimit) {
        Assertions.assertThat(response.time()).isLessThan(upperLimit);
    }

    public static void assertResponseHeaderEquals(Response response, String header, String value) {
        Assertions.assertThat(response.header(header)).isEqualTo(value);
    }

    public static void assertResponseHeaderContains(Response response, String header, String value) {
        Assertions.assertThat(response.header(header)).contains(value);
    }

    public static void assertContentTypeEquals(Response response, String value) {
        assertResponseHeaderEquals(response, "Content-Type", value);
    }

    public static void assertAuthHeaderContains(Response response, String value) {
        assertResponseHeaderContains(response, "WWW-Authenticate", value);
    }

    public static void assertResponseSchema(Response response, String schemaPath) {
        response.then()
                .assertThat()
                .body(JsonSchemaValidator.matchesJsonSchemaInClasspath(schemaPath));
    }
}
