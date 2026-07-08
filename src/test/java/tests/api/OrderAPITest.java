package tests.api;

import api.OrderApi;
import base.BaseAPITest;
import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.Test;
import pojo.CartItem;
import pojo.Order;

import java.util.List;

public class OrderAPITest extends BaseAPITest {

    @Test(description = "POST /orders - Create a new order")
    public void testCreateOrder() {
        CartItem item1 = new CartItem(1, 2);
        CartItem item2 = new CartItem(3, 1);
        Order order = new Order(1, List.of(item1, item2));

        Response response = OrderApi.createOrder(order);

        Assert.assertEquals(response.getStatusCode(), 200);
        Assert.assertNotNull(response.jsonPath().getInt("id"), "Created order should have an ID");
        Assert.assertEquals(response.jsonPath().getInt("userId"), 1);
    }

    @Test(description = "GET /orders - Fetch all orders")
    public void testGetAllOrders() {
        Response response = OrderApi.getAllOrders();

        Assert.assertEquals(response.getStatusCode(), 200);
        List<Integer> ids = response.jsonPath().getList("id");
        Assert.assertTrue(ids.size() > 0, "Orders list should not be empty");
    }

    @Test(description = "GET /orders/{id} - Fetch order by ID")
    public void testGetOrderById() {
        Response response = OrderApi.getOrder(1);

        Assert.assertEquals(response.getStatusCode(), 200);
        Assert.assertNotNull(response.jsonPath().getInt("id"), "Order ID should not be null");
        Assert.assertNotNull(response.jsonPath().getList("products"), "Order should have products");
    }

    @Test(description = "GET /orders/user/{userId} - Fetch orders by user ID")
    public void testGetOrdersByUser() {
        Response response = OrderApi.getOrdersByUser(1);

        Assert.assertEquals(response.getStatusCode(), 200);
        List<Integer> userIds = response.jsonPath().getList("userId");
        Assert.assertTrue(userIds.stream().allMatch(id -> id == 1),
                "All orders should belong to user 1");
    }

    @Test(description = "POST /orders - Create order and verify response structure")
    public void testCreateOrderResponseStructure() {
        CartItem item = new CartItem(5, 3);
        Order order = new Order(2, List.of(item));

        Response response = OrderApi.createOrder(order);

        Assert.assertEquals(response.getStatusCode(), 200);
        Assert.assertNotNull(response.jsonPath().get("id"));
        Assert.assertNotNull(response.jsonPath().get("userId"));
        Assert.assertNotNull(response.jsonPath().get("date"));
        Assert.assertNotNull(response.jsonPath().get("products"));
    }
}