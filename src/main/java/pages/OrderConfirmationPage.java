package pages;

import org.openqa.selenium.By;

public class OrderConfirmationPage extends BasePage {

    private final By completeHeader = By.cssSelector(".complete-header");
    private final By completeText = By.cssSelector(".complete-text");
    private final By ponyExpressImage = By.cssSelector(".pony_express");
    private final By backHomeButton = By.id("back-to-products");

    public boolean isOrderConfirmed() {
        return isDisplayed(completeHeader);
    }

    public String getSuccessMessage() {
        return getText(completeHeader);
    }

    public String getCompletionText() {
        return getText(completeText);
    }

    public boolean isPonyExpressImageDisplayed() {
        return isDisplayed(ponyExpressImage);
    }

    public void clickBackHome() {
        click(backHomeButton);
    }
}