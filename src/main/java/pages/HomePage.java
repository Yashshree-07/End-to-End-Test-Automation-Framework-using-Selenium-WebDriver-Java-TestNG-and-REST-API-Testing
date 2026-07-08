package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import java.util.List;

public class HomePage extends BasePage {

    private final By inventoryContainer = By.id("inventory_container");
    private final By inventoryItems = By.cssSelector(".inventory_item");
    private final By cartIcon = By.cssSelector(".shopping_cart_link");
    private final By cartBadge = By.cssSelector(".shopping_cart_badge");
    private final By burgerMenu = By.id("react-burger-menu-btn");
    private final By logoutLink = By.id("logout_sidebar_link");

    private By addToCartButton(String productName) {
        return By.xpath("//div[@class='inventory_item_name' and text()='" + productName + "']" +
                "/ancestor::div[@class='inventory_item']//button[contains(@class,'btn_inventory')]");
    }

    private By productNameLabel(String productName) {
        return By.xpath("//div[@class='inventory_item_name' and text()='" + productName + "']");
    }

    private By productPriceLabel(String productName) {
        return By.xpath("//div[@class='inventory_item_name' and text()='" + productName + "']" +
                "/ancestor::div[@class='inventory_item']//div[@class='inventory_item_price']");
    }

    public boolean isHomePageLoaded() {
        return isDisplayed(inventoryContainer);
    }

    public void addProductToCart(String productName) {
        click(addToCartButton(productName));
    }

    public void removeProductFromCart(String productName) {
        click(addToCartButton(productName));
    }

    public boolean isProductDisplayed(String productName) {
        return isDisplayed(productNameLabel(productName));
    }

    public String getProductPrice(String productName) {
        return getText(productPriceLabel(productName));
    }

    public String getAddToCartButtonText(String productName) {
        return getText(addToCartButton(productName));
    }

    public int getCartItemCount() {
        if (isDisplayed(cartBadge)) {
            return Integer.parseInt(getText(cartBadge));
        }
        return 0;
    }

    public void goToCart() {
        click(cartIcon);
    }

    public void logout() {
        click(burgerMenu);
        click(logoutLink);
    }

    public int getProductCount() {
        return findElements(inventoryItems).size();
    }
}