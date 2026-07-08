package api;

import io.restassured.response.Response;
import pojo.User;
import utils.APIUtils;
import utils.ConfigReader;

import static io.restassured.RestAssured.given;

public class UserApi {

    private static final String ENDPOINT = ConfigReader.get("api.users.endpoint");

    public static Response login(String username, String password) {
        String body = String.format("{\"username\":\"%s\",\"password\":\"%s\"}", username, password);
        return given()
                .spec(APIUtils.getRequestSpec())
                .body(body)
                .when()
                .post("/auth/login");
    }

    public static Response createUser(User user) {
        return given()
                .spec(APIUtils.getRequestSpec())
                .body(user)
                .when()
                .post(ENDPOINT);
    }

    public static Response getUser(int id) {
        return given()
                .spec(APIUtils.getRequestSpec())
                .when()
                .get(ENDPOINT + "/{id}", id);
    }

    public static Response updateUser(int id, User user) {
        return given()
                .spec(APIUtils.getRequestSpec())
                .body(user)
                .when()
                .put(ENDPOINT + "/{id}", id);
    }

    public static Response deleteUser(int id) {
        return given()
                .spec(APIUtils.getRequestSpec())
                .when()
                .delete(ENDPOINT + "/{id}", id);
    }
}