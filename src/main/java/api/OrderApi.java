package api;

import io.restassured.response.Response;
import pojo.Order;
import utils.APIUtils;
import utils.ConfigReader;

import static io.restassured.RestAssured.given;

public class OrderApi {

    private static final String ENDPOINT = ConfigReader.get("api.orders.endpoint");

    public static Response createOrder(Order order) {
        return given()
                .spec(APIUtils.getRequestSpec())
                .body(order)
                .when()
                .post(ENDPOINT);
    }

    public static Response getAllOrders() {
        return given()
                .spec(APIUtils.getRequestSpec())
                .when()
                .get(ENDPOINT);
    }

    public static Response getOrder(int id) {
        return given()
                .spec(APIUtils.getRequestSpec())
                .when()
                .get(ENDPOINT + "/{id}", id);
    }

    public static Response getOrdersByUser(int userId) {
        return given()
                .spec(APIUtils.getRequestSpec())
                .when()
                .get(ENDPOINT + "/user/{userId}", userId);
    }
}