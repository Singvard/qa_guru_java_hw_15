package tests;

import api.UserApiClient;
import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import utils.ResponseAssertions;

import java.util.Map;

class UserTest extends BaseTest {

    private UserApiClient userApi;

    @BeforeEach
    void setApiClient() {
        userApi = new UserApiClient(requestSpec);
    }

    @Test
    @DisplayName("Получение списка пользователей")
    void testGetUsersList() {
        // Arrange
        final var pageNumber = 2;
        final var expectedUsersCount = 6;
        final var expectedId = 7;
        final var expectedEmail = "michael.lawson@reqres.in";
        final var expectedFirstName = "Michael";
        final var expectedLastName = "Lawson";
        // Act
        var response = userApi.getUserPage(pageNumber);
        var users = userApi.extractUsersList(response);
        var firstUser = users.get(0);
        // Assert
        ResponseAssertions.assertStatusCodeIs200(response);
        ResponseAssertions.assertJsonFieldEquals(response, "page", pageNumber);
        ResponseAssertions.assertJsonFieldEquals(response, "per_page", expectedUsersCount);

        Assertions.assertThat(users).as("Список пользователей").hasSize(expectedUsersCount);

        firstUser.assertIdEquals(expectedId);
        firstUser.assertEmailEquals(expectedEmail);
        firstUser.assertFirstNameEquals(expectedFirstName);
        firstUser.assertLastNameEquals(expectedLastName);
        firstUser.assertAvatarIsNotNull();
    }

    @Test
    @DisplayName("Просмотр пользователя")
    void testGetSingleUser() {
        // Arrange
        final var userId = 2;
        final var expectedEmail = "janet.weaver@reqres.in";
        final var expectedFirstName = "Janet";
        final var expectedLastName = "Weaver";
        // Act
        var response = userApi.getUserById(userId);
        // Assert
        ResponseAssertions.assertStatusCodeIs200(response);
        ResponseAssertions.assertJsonFieldEquals(response, "data.id", userId);
        ResponseAssertions.assertJsonFieldEquals(response, "data.email", expectedEmail);
        ResponseAssertions.assertJsonFieldEquals(response, "data.first_name", expectedFirstName);
        ResponseAssertions.assertJsonFieldEquals(response, "data.last_name", expectedLastName);
    }

    @Test
    @DisplayName("Несуществующий пользователь")
    void testUserNotFound() {
        // Arrange
        final var userId = 23;
        // Act
        var response = userApi.getUserById(userId);
        // Assert
        ResponseAssertions.assertStatusCodeIs404(response);
    }

    @Test
    @DisplayName("Создание пользователя")
    void testCreateUser() {
        // Arrange
        final var name = faker.name().name();
        final var job = faker.job().title();
        final var requestBody = Map.of(
                "name", name,
                "job", job
        );
        // Act
        var response = userApi.createUser(requestBody);
        var user = userApi.extractUserResponse(response);
        // Assert
        ResponseAssertions.assertStatusCodeIs201(response);

        user.assertNameEquals(name);
        user.assertJobEquals(job);
        user.assertIdIsNotNull();
        user.assertCreatedAtIsNotNull();
    }

    @Test
    @DisplayName("Изменение пользователя методом PUT")
    void testUpdateUserPut() {
        // Arrange
        final var userId = 2;
        final var newName = faker.name().name();
        final var newJob = faker.job().title();
        final var requestBody = Map.of(
                "name", newName,
                "job", newJob
        );
        // Act
        var response = userApi.updateUserByPut(userId, requestBody);
        var user = userApi.extractUserResponse(response);
        // Assert
        ResponseAssertions.assertStatusCodeIs200(response);

        user.assertNameEquals(newName);
        user.assertJobEquals(newJob);
        user.assertUpdatedAtIsNotNull();
    }

    @Test
    @DisplayName("Изменение пользователя методом PATCH")
    void testUpdateUserPatch() {
        // Arrange
        final var userId = 2;
        final var newName = faker.name().name();
        final var newJob = faker.job().title();
        final var requestBody = Map.of(
                "name", newName,
                "job", newJob
        );
        // Act
        var response = userApi.updateUserByPatch(userId, requestBody);
        var user = userApi.extractUserResponse(response);
        // Assert
        ResponseAssertions.assertStatusCodeIs200(response);
        user.assertNameEquals(newName);
        user.assertJobEquals(newJob);
        user.assertUpdatedAtIsNotNull();
    }

    @Test
    @DisplayName("Удаление пользователя")
    void testDeleteUser() {
        // Arrange
        final var userId = 2;
        // Act
        var response = userApi.deleteUser(userId);
        // Assert
        ResponseAssertions.assertStatusCodeIs204(response);
    }
}
