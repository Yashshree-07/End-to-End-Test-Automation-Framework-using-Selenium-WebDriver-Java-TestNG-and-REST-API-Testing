package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import java.util.List;
import java.util.stream.Collectors;

public class CartPage extends BasePage {

    private final By cartTitle = By.cssSelector(".title");
    private final By cartItems = By.cssSelector(".cart_item");
    private final By checkoutButton = By.id("checkout");
    private final By continueShoppingButton = By.id("continue-shopping");
    private final By cartItemNames = By.cssSelector(".inventory_item_name");

    private By removeButton(String productName) {
        return By.xpath("//div[@class='inventory_item_name' and text()='" + productName + "']" +
                "/ancestor::div[@class='cart_item']//button[contains(@id,'remove')]");
    }

    private By cartItemQuantity(String productName) {
        return By.xpath("//div[@class='inventory_item_name' and text()='" + productName + "']" +
                "/ancestor::div[@class='cart_item']//div[@class='cart_quantity']");
    }

    public boolean isCartPageLoaded() {
        return isDisplayed(cartTitle) && getText(cartTitle).equals("Your Cart");
    }

    public int getCartItemCount() {
        return findElements(cartItems).size();
    }

    public boolean isProductInCart(String productName) {
        return isDisplayed(By.xpath("//div[@class='inventory_item_name' and text()='" + productName + "']"));
    }

    public String getProductQuantity(String productName) {
        return getText(cartItemQuantity(productName));
    }

    public void removeProduct(String productName) {
        click(removeButton(productName));
    }

    public void clickCheckout() {
        click(checkoutButton);
    }

    public void clickContinueShopping() {
        click(continueShoppingButton);
    }

    public List<String> getCartProductNames() {
        return findElements(cartItemNames).stream()
                .map(WebElement::getText)
                .collect(Collectors.toList());
    }
}