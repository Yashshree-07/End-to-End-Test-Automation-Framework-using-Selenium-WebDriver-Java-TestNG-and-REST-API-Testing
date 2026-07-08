package tests.ui;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.CartPage;
import pages.HomePage;
import pages.LoginPage;
import utils.ConfigReader;

public class CartUITest extends BaseTest {

    private void login() {
        LoginPage loginPage = new LoginPage();
        loginPage.login(ConfigReader.get("app.username"), ConfigReader.get("app.password"));
    }

    @Test(description = "Verify single product can be added to cart")
    public void testAddSingleProductToCart() {
        login();
        HomePage homePage = new HomePage();

        homePage.addProductToCart("Sauce Labs Backpack");
        Assert.assertEquals(homePage.getCartItemCount(), 1, "Cart badge should show 1");
        Assert.assertEquals(homePage.getAddToCartButtonText("Sauce Labs Backpack"),
                "Remove", "Button text should change to Remove");
    }

    @Test(description = "Verify multiple products can be added to cart")
    public void testAddMultipleProductsToCart() {
        login();
        HomePage homePage = new HomePage();

        homePage.addProductToCart("Sauce Labs Backpack");
        homePage.addProductToCart("Sauce Labs Bike Light");
        homePage.addProductToCart("Sauce Labs Bolt T-Shirt");

        Assert.assertEquals(homePage.getCartItemCount(), 3, "Cart badge should show 3");
    }

    @Test(description = "Verify product can be removed from cart")
    public void testRemoveProductFromCart() {
        login();
        HomePage homePage = new HomePage();

        homePage.addProductToCart("Sauce Labs Backpack");
        homePage.addProductToCart("Sauce Labs Bike Light");
        Assert.assertEquals(homePage.getCartItemCount(), 2, "Cart should have 2 items");

        homePage.removeProductFromCart("Sauce Labs Backpack");
        Assert.assertEquals(homePage.getCartItemCount(), 1, "Cart should have 1 item after removal");
        Assert.assertEquals(homePage.getAddToCartButtonText("Sauce Labs Backpack"),
                "Add to cart", "Button text should revert to Add to cart");
    }

    @Test(description = "Verify cart page shows correct items")
    public void testCartPageDisplaysCorrectItems() {
        login();
        HomePage homePage = new HomePage();

        homePage.addProductToCart("Sauce Labs Fleece Jacket");
        homePage.goToCart();

        CartPage cartPage = new CartPage();
        Assert.assertTrue(cartPage.isCartPageLoaded(), "Cart page should be loaded");
        Assert.assertTrue(cartPage.isProductInCart("Sauce Labs Fleece Jacket"),
                "Product should appear in cart");
    }

    @Test(description = "Verify continue shopping navigates back to products")
    public void testContinueShopping() {
        login();
        HomePage homePage = new HomePage();
        homePage.goToCart();

        CartPage cartPage = new CartPage();
        cartPage.clickContinueShopping();

        Assert.assertTrue(homePage.isHomePageLoaded(), "Should return to home page");
    }
}