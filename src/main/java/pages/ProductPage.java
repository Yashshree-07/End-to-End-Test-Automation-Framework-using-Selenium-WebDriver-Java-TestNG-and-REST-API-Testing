package pages;

import org.openqa.selenium.By;

public class ProductPage extends BasePage {

    private final By productName = By.cssSelector(".inventory_details_name");
    private final By productDescription = By.cssSelector(".inventory_details_desc");
    private final By productPrice = By.cssSelector(".inventory_details_price");
    private final By addToCartButton = By.cssSelector(".btn_inventory");
    private final By backButton = By.id("back-to-products");

    public String getProductName() {
        return getText(productName);
    }

    public String getProductDescription() {
        return getText(productDescription);
    }

    public String getProductPrice() {
        return getText(productPrice);
    }

    public String getAddToCartButtonText() {
        return getText(addToCartButton);
    }

    public void clickAddToCart() {
        click(addToCartButton);
    }

    public void clickBack() {
        click(backButton);
    }

    public boolean isProductPageLoaded() {
        return isDisplayed(productName);
    }
}