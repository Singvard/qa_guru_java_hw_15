package api;

import io.restassured.RestAssured;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import models.User;
import models.UserResponse;

import java.util.List;
import java.util.Map;

public class UserApiClient extends ApiClient {

    public UserApiClient(RequestSpecification requestSpec) {
        super(requestSpec);
    }

    public Response getUserPage(int page) {
        return RestAssured.given(requestSpec)
                .when()
                .get("/users?page=" + page)
                .then()
                .extract()
                .response();
    }

    public Response getUserById(int userId) {
        return RestAssured.given(requestSpec)
                .when()
                .get("/users/" + userId)
                .then()
                .extract()
                .response();
    }

    public Response createUser(Map<String, String> userData) {
        return RestAssured.given(requestSpec)
                .body(userData)
                .when()
                .post("/users")
                .then()
                .extract()
                .response();
    }

    public Response updateUserByPut(int userId, Map<String, String> userData) {
        return RestAssured.given(requestSpec)
                .body(userData)
                .when()
                .put("/users/" + userId)
                .then()
                .extract()
                .response();
    }

    public Response updateUserByPatch(int userId, Map<String, String> userData) {
        return RestAssured.given(requestSpec)
                .body(userData)
                .when()
                .patch("/users/" + userId)
                .then()
                .extract()
                .response();
    }

    public Response deleteUser(int userId) {
        return RestAssured.given(requestSpec)
                .when()
                .delete("/users/" + userId)
                .then()
                .extract()
                .response();
    }

    public List<User> extractUsersList(Response response) {
        return response.jsonPath().getList("data", User.class);
    }

    public UserResponse extractUserResponse(Response response) {
        return response.as(UserResponse.class);
    }
}
