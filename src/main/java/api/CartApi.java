package api;

import io.restassured.response.Response;
import pojo.Cart;
import utils.APIUtils;
import utils.ConfigReader;

import static io.restassured.RestAssured.given;

public class CartApi {

    private static final String ENDPOINT = ConfigReader.get("api.carts.endpoint");

    public static Response getAllCarts() {
        return given()
                .spec(APIUtils.getRequestSpec())
                .when()
                .get(ENDPOINT);
    }

    public static Response getCart(int id) {
        return given()
                .spec(APIUtils.getRequestSpec())
                .when()
                .get(ENDPOINT + "/{id}", id);
    }

    public static Response getCartsByUser(int userId) {
        return given()
                .spec(APIUtils.getRequestSpec())
                .when()
                .get(ENDPOINT + "/user/{userId}", userId);
    }

    public static Response createCart(Cart cart) {
        return given()
                .spec(APIUtils.getRequestSpec())
                .body(cart)
                .when()
                .post(ENDPOINT);
    }

    public static Response updateCart(int id, Cart cart) {
        return given()
                .spec(APIUtils.getRequestSpec())
                .body(cart)
                .when()
                .put(ENDPOINT + "/{id}", id);
    }

    public static Response deleteCart(int id) {
        return given()
                .spec(APIUtils.getRequestSpec())
                .when()
                .delete(ENDPOINT + "/{id}", id);
    }
}