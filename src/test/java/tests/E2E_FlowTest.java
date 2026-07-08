package tests;

import base.BaseTest;
import api.CartApi;
import api.ProductApi;
import io.restassured.path.json.JsonPath;
import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.*;
import utils.LogUtils;

public class E2E_FlowTest extends BaseTest {

    @Test(description = "Complete E2E flow: Login, Browse, Add to Cart, Checkout, Verify via API")
    public void testE2EFlow() {
        // Step 1: Login via UI
        LoginPage loginPage = new LoginPage();
        Assert.assertTrue(loginPage.isLoginPageLoaded(), "Login page should be loaded");
        loginPage.login("standard_user", "secret_sauce");

        // Step 2: Verify home page loaded
        HomePage homePage = new HomePage();
        Assert.assertTrue(homePage.isHomePageLoaded(), "Home page should be loaded after login");
        LogUtils.info(getClass(), "Successfully logged in");

        // Step 3: Add product to cart via UI
        String productName = "Sauce Labs Backpack";
        homePage.addProductToCart(productName);
        Assert.assertEquals(homePage.getCartItemCount(), 1, "Cart badge should show 1 item");
        LogUtils.info(getClass(), "Added '{}' to cart", productName);

        // Step 4: Verify via API that product exists in catalog
        Response productsResponse = ProductApi.getAllProducts();
        Assert.assertEquals(productsResponse.getStatusCode(), 200, "GET /products should return 200");
        String firstProductTitle = JsonPath.from(productsResponse.asString()).getString("title[0]");
        Assert.assertNotNull(firstProductTitle, "Product catalog should not be empty");
        LogUtils.info(getClass(), "Verified product catalog via API. First product: {}", firstProductTitle);

        // Step 5: Add a second product
        String secondProduct = "Sauce Labs Bike Light";
        homePage.addProductToCart(secondProduct);
        Assert.assertEquals(homePage.getCartItemCount(), 2, "Cart badge should show 2 items");

        // Step 6: Remove first product from cart via UI
        homePage.removeProductFromCart(productName);
        Assert.assertEquals(homePage.getCartItemCount(), 1, "Cart badge should show 1 item after removal");
        LogUtils.info(getClass(), "Removed '{}' from cart", productName);

        // Step 7: Go to cart page
        homePage.goToCart();
        CartPage cartPage = new CartPage();
        Assert.assertTrue(cartPage.isCartPageLoaded(), "Cart page should be loaded");
        Assert.assertTrue(cartPage.isProductInCart(secondProduct), "Second product should still be in cart");
        Assert.assertEquals(cartPage.getCartItemCount(), 1, "Cart should have 1 item");

        // Step 8: Proceed to checkout
        cartPage.clickCheckout();

        // Step 9: Fill checkout info
        CheckoutPage checkoutPage = new CheckoutPage();
        Assert.assertTrue(checkoutPage.isCheckoutStepOneLoaded(), "Checkout step one should be loaded");
        checkoutPage.completeCheckout("John", "Doe", "12345");

        // Step 10: Verify order confirmation
        OrderConfirmationPage confirmationPage = new OrderConfirmationPage();
        Assert.assertTrue(confirmationPage.isOrderConfirmed(), "Order should be confirmed");
        Assert.assertEquals(confirmationPage.getSuccessMessage(), "Thank you for your order!");
        LogUtils.info(getClass(), "Order completed successfully");

        // Step 11: Verify cart API returns valid data
        Response cartResponse = CartApi.getAllCarts();
        Assert.assertEquals(cartResponse.getStatusCode(), 200, "GET /carts should return 200");
        LogUtils.info(getClass(), "Verified cart API returns data successfully");
    }
}