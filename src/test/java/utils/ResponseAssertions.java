package utils;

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
}
