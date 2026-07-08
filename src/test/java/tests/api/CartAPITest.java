package tests.api;

import api.CartApi;
import base.BaseAPITest;
import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.Test;
import pojo.Cart;
import pojo.CartItem;

import java.util.List;

public class CartAPITest extends BaseAPITest {

    @Test(description = "GET /carts - Fetch all carts")
    public void testGetAllCarts() {
        Response response = CartApi.getAllCarts();

        Assert.assertEquals(response.getStatusCode(), 200);
        List<Integer> ids = response.jsonPath().getList("id");
        Assert.assertTrue(ids.size() > 0, "Carts list should not be empty");
    }

    @Test(description = "GET /carts/{id} - Fetch cart by ID")
    public void testGetCartById() {
        Response response = CartApi.getCart(1);

        Assert.assertEquals(response.getStatusCode(), 200);
        Assert.assertNotNull(response.jsonPath().getInt("id"), "Cart ID should not be null");
        Assert.assertNotNull(response.jsonPath().getList("products"), "Cart should have products");
    }

    @Test(description = "GET /carts/user/{userId} - Fetch carts by user ID")
    public void testGetCartsByUser() {
        Response response = CartApi.getCartsByUser(1);

        Assert.assertEquals(response.getStatusCode(), 200);
        List<Integer> userIds = response.jsonPath().getList("userId");
        Assert.assertTrue(userIds.stream().allMatch(id -> id == 1),
                "All carts should belong to user 1");
    }

    @Test(description = "POST /carts - Create a new cart")
    public void testCreateCart() {
        CartItem item1 = new CartItem(1, 2);
        CartItem item2 = new CartItem(2, 1);
        Cart cart = new Cart(1, List.of(item1, item2));

        Response response = CartApi.createCart(cart);

        Assert.assertEquals(response.getStatusCode(), 200);
        Assert.assertNotNull(response.jsonPath().getInt("id"), "Created cart should have an ID");
        Assert.assertEquals(response.jsonPath().getInt("userId"), 1);
    }

    @Test(description = "PUT /carts/{id} - Update cart")
    public void testUpdateCart() {
        CartItem item = new CartItem(3, 5);
        Cart cart = new Cart(1, List.of(item));

        Response response = CartApi.updateCart(1, cart);

        Assert.assertEquals(response.getStatusCode(), 200);
        int productId = response.jsonPath().getInt("products[0].productId");
        Assert.assertEquals(productId, 3);
    }

    @Test(description = "DELETE /carts/{id} - Delete a cart")
    public void testDeleteCart() {
        Response response = CartApi.deleteCart(1);

        Assert.assertEquals(response.getStatusCode(), 200);
    }

    @Test(description = "POST /carts - Create cart with empty items")
    public void testCreateEmptyCart() {
        Cart cart = new Cart(1, List.of());

        Response response = CartApi.createCart(cart);

        Assert.assertEquals(response.getStatusCode(), 200);
    }
}