package pages;

import org.openqa.selenium.By;

public class CheckoutPage extends BasePage {

    // Step 1
    private final By firstNameInput = By.id("first-name");
    private final By lastNameInput = By.id("last-name");
    private final By postalCodeInput = By.id("postal-code");
    private final By continueButton = By.id("continue");
    private final By cancelButton = By.id("cancel");

    // Step 2 (Overview)
    private final By overviewTitle = By.cssSelector(".title");
    private final By finishButton = By.id("finish");
    private final By cancelOverviewButton = By.id("cancel");
    private final By paymentInfo = By.xpath("//div[@data-test='payment-info-value']");
    private final By shippingInfo = By.xpath("//div[@data-test='shipping-info-value']");
    private final By itemTotal = By.xpath("//div[@data-test='subtotal-label']");
    private final By tax = By.xpath("//div[@data-test='tax-label']");
    private final By total = By.xpath("//div[@data-test='total-label']");

    public void enterCheckoutInfo(String firstName, String lastName, String postalCode) {
        sendKeys(firstNameInput, firstName);
        sendKeys(lastNameInput, lastName);
        sendKeys(postalCodeInput, postalCode);
    }

    public void clickContinue() {
        click(continueButton);
    }

    public void clickCancel() {
        click(cancelButton);
    }

    public boolean isCheckoutStepOneLoaded() {
        return isDisplayed(firstNameInput);
    }

    public boolean isCheckoutOverviewLoaded() {
        return isDisplayed(overviewTitle) && getText(overviewTitle).equals("Checkout: Overview");
    }

    public String getPaymentInfo() {
        return getText(paymentInfo);
    }

    public String getShippingInfo() {
        return getText(shippingInfo);
    }

    public String getItemTotal() {
        return getText(itemTotal);
    }

    public String getTax() {
        return getText(tax);
    }

    public String getTotalPrice() {
        return getText(total);
    }

    public void clickFinish() {
        click(finishButton);
    }

    public void completeCheckout(String firstName, String lastName, String postalCode) {
        enterCheckoutInfo(firstName, lastName, postalCode);
        clickContinue();
        clickFinish();
    }
}