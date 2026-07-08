package tests.api;

import api.UserApi;
import base.BaseAPITest;
import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import pojo.User;

public class UserAPITest extends BaseAPITest {

    @Test(description = "GET /users/{id} - Fetch user by ID")
    public void testGetUserById() {
        Response response = UserApi.getUser(1);

        Assert.assertEquals(response.getStatusCode(), 200);
        Assert.assertNotNull(response.jsonPath().getInt("id"), "User ID should not be null");
        Assert.assertNotNull(response.jsonPath().getString("username"), "Username should not be null");
        Assert.assertNotNull(response.jsonPath().getString("email"), "Email should not be null");
    }

    @Test(description = "POST /users - Create a new user")
    public void testCreateUser() {
        User user = new User("testuser", "test123", "Test", "User", "test@example.com");

        Response response = UserApi.createUser(user);

        Assert.assertEquals(response.getStatusCode(), 200);
        Assert.assertNotNull(response.jsonPath().getInt("id"), "Created user should have an ID");
    }

    @Test(description = "PUT /users/{id} - Update existing user")
    public void testUpdateUser() {
        User user = new User("updateduser", "newpass", "Updated", "User", "updated@example.com");

        Response response = UserApi.updateUser(1, user);

        Assert.assertEquals(response.getStatusCode(), 200);
        Assert.assertEquals(response.jsonPath().getString("username"), "updateduser");
    }

    @Test(description = "DELETE /users/{id} - Delete a user")
    public void testDeleteUser() {
        Response response = UserApi.deleteUser(1);

        Assert.assertEquals(response.getStatusCode(), 200);
    }

    @Test(description = "POST /auth/login - Login with valid credentials")
    public void testLoginWithValidCredentials() {
        Response response = UserApi.login("mor_2314", "83r5^_");

        Assert.assertEquals(response.getStatusCode(), 200);
        Assert.assertNotNull(response.jsonPath().getString("token"), "Login should return a token");
    }

    @Test(description = "POST /auth/login - Login with invalid credentials returns error")
    public void testLoginWithInvalidCredentials() {
        Response response = UserApi.login("invalid_user", "wrong_password");

        Assert.assertEquals(response.getStatusCode(), 401);
    }
}