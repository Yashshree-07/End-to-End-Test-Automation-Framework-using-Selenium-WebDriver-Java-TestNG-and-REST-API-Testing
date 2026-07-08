package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.Select;
import utils.DriverManager;
import utils.WaitUtils;

import java.util.List;

public class BasePage {

    protected WebDriver driver;

    public BasePage() {
        this.driver = DriverManager.getDriver();
    }

    public void click(By locator) {
        WaitUtils.waitForClickable(driver, locator).click();
    }

    public void click(WebElement element) {
        WaitUtils.waitForClickable(driver, element).click();
    }

    public void sendKeys(By locator, String text) {
        WebElement element = WaitUtils.waitForVisibility(driver, locator);
        element.clear();
        element.sendKeys(text);
    }

    public void sendKeys(WebElement element, String text) {
        WaitUtils.waitForVisibility(driver, element);
        element.clear();
        element.sendKeys(text);
    }

    public String getText(By locator) {
        return WaitUtils.waitForVisibility(driver, locator).getText();
    }

    public String getText(WebElement element) {
        return WaitUtils.waitForVisibility(driver, element).getText();
    }

    public String getAttribute(By locator, String attribute) {
        return WaitUtils.waitForVisibility(driver, locator).getAttribute(attribute);
    }

    public boolean isDisplayed(By locator) {
        try {
            return driver.findElement(locator).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    public boolean isDisplayed(By locator, int timeoutSeconds) {
        try {
            WaitUtils.waitForVisibility(driver, locator, timeoutSeconds);
            return true;
        } catch (Exception e) {
            return false;
        }
    }

    public List<WebElement> findElements(By locator) {
        return driver.findElements(locator);
    }

    public WebElement findElement(By locator) {
        return driver.findElement(locator);
    }

    public void selectByVisibleText(By locator, String text) {
        new Select(findElement(locator)).selectByVisibleText(text);
    }

    public void hover(By locator) {
        Actions actions = new Actions(driver);
        actions.moveToElement(findElement(locator)).perform();
    }

    public void scrollToElement(By locator) {
        Actions actions = new Actions(driver);
        actions.moveToElement(findElement(locator)).perform();
    }

    public String getPageTitle() {
        return driver.getTitle();
    }

    public String getCurrentUrl() {
        return driver.getCurrentUrl();
    }
}