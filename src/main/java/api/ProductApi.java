package api;

import io.restassured.response.Response;
import pojo.Product;
import utils.APIUtils;
import utils.ConfigReader;

import static io.restassured.RestAssured.given;

public class ProductApi {

    private static final String ENDPOINT = ConfigReader.get("api.products.endpoint");

    public static Response getAllProducts() {
        return given()
                .spec(APIUtils.getRequestSpec())
                .when()
                .get(ENDPOINT);
    }

    public static Response getProduct(int id) {
        return given()
                .spec(APIUtils.getRequestSpec())
                .when()
                .get(ENDPOINT + "/{id}", id);
    }

    public static Response createProduct(Product product) {
        return given()
                .spec(APIUtils.getRequestSpec())
                .body(product)
                .when()
                .post(ENDPOINT);
    }

    public static Response updateProduct(int id, Product product) {
        return given()
                .spec(APIUtils.getRequestSpec())
                .body(product)
                .when()
                .put(ENDPOINT + "/{id}", id);
    }

    public static Response deleteProduct(int id) {
        return given()
                .spec(APIUtils.getRequestSpec())
                .when()
                .delete(ENDPOINT + "/{id}", id);
    }
}