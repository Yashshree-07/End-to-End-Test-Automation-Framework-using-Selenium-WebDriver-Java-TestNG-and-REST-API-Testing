package tests.api;

import api.ProductApi;
import base.BaseAPITest;
import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.Test;
import pojo.Product;

import java.util.List;

public class ProductAPITest extends BaseAPITest {

    @Test(description = "GET /products - Fetch all products")
    public void testGetAllProducts() {
        Response response = ProductApi.getAllProducts();

        Assert.assertEquals(response.getStatusCode(), 200);
        List<Integer> ids = response.jsonPath().getList("id");
        Assert.assertTrue(ids.size() > 0, "Product list should not be empty");
    }

    @Test(description = "GET /products/{id} - Fetch single product by ID")
    public void testGetProductById() {
        Response response = ProductApi.getProduct(1);

        Assert.assertEquals(response.getStatusCode(), 200);
        Assert.assertEquals(response.jsonPath().getInt("id"), 1);
        Assert.assertNotNull(response.jsonPath().getString("title"), "Product title should not be null");
        Assert.assertTrue(response.jsonPath().getDouble("price") > 0, "Product price should be positive");
    }

    @Test(description = "POST /products - Create a new product")
    public void testCreateProduct() {
        Product product = new Product("Test Product", 29.99,
                "A test product description", "electronics",
                "https://example.com/image.png");

        Response response = ProductApi.createProduct(product);

        Assert.assertEquals(response.getStatusCode(), 200);
        Assert.assertNotNull(response.jsonPath().getInt("id"), "Created product should have an ID");
        Assert.assertEquals(response.jsonPath().getString("title"), "Test Product");
    }

    @Test(description = "PUT /products/{id} - Update existing product")
    public void testUpdateProduct() {
        Product product = new Product("Updated Product", 19.99,
                "Updated description", "books",
                "https://example.com/updated.png");

        Response response = ProductApi.updateProduct(1, product);

        Assert.assertEquals(response.getStatusCode(), 200);
        Assert.assertEquals(response.jsonPath().getString("title"), "Updated Product");
    }

    @Test(description = "DELETE /products/{id} - Delete a product")
    public void testDeleteProduct() {
        Response response = ProductApi.deleteProduct(1);

        Assert.assertEquals(response.getStatusCode(), 200);
    }

    @Test(description = "GET /products - Verify product response structure")
    public void testProductResponseStructure() {
        Response response = ProductApi.getProduct(1);

        Assert.assertEquals(response.getStatusCode(), 200);
        Assert.assertNotNull(response.jsonPath().get("id"));
        Assert.assertNotNull(response.jsonPath().get("title"));
        Assert.assertNotNull(response.jsonPath().get("price"));
        Assert.assertNotNull(response.jsonPath().get("description"));
        Assert.assertNotNull(response.jsonPath().get("category"));
    }
}