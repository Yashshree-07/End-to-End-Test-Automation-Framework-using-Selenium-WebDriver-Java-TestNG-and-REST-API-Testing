package tests.ui;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.HomePage;
import pages.LoginPage;
import utils.ConfigReader;

public class LoginUITest extends BaseTest {

    @Test(description = "Verify user can login with valid credentials")
    public void testValidLogin() {
        LoginPage loginPage = new LoginPage();
        Assert.assertTrue(loginPage.isLoginPageLoaded(), "Login page should be loaded");

        loginPage.login(ConfigReader.get("app.username"), ConfigReader.get("app.password"));

        HomePage homePage = new HomePage();
        Assert.assertTrue(homePage.isHomePageLoaded(), "Home page should be displayed after valid login");
    }

    @Test(description = "Verify error message on invalid login")
    public void testInvalidLogin() {
        LoginPage loginPage = new LoginPage();
        loginPage.login("invalid_user", "wrong_password");

        Assert.assertTrue(loginPage.isErrorMessageDisplayed(), "Error message should be displayed");
        Assert.assertTrue(loginPage.getErrorMessage().contains("Epic sadface"),
                "Error message should contain 'Epic sadface'");
    }

    @Test(description = "Verify error on empty username")
    public void testLoginWithEmptyUsername() {
        LoginPage loginPage = new LoginPage();
        loginPage.login("", ConfigReader.get("app.password"));

        Assert.assertTrue(loginPage.isErrorMessageDisplayed(), "Error message should be displayed");
        Assert.assertTrue(loginPage.getErrorMessage().toLowerCase().contains("username"),
                "Error should mention username");
    }

    @Test(description = "Verify error on empty password")
    public void testLoginWithEmptyPassword() {
        LoginPage loginPage = new LoginPage();
        loginPage.login(ConfigReader.get("app.username"), "");

        Assert.assertTrue(loginPage.isErrorMessageDisplayed(), "Error message should be displayed");
        Assert.assertTrue(loginPage.getErrorMessage().toLowerCase().contains("password"),
                "Error should mention password");
    }

    @Test(description = "Verify locked out user cannot login")
    public void testLockedOutUserLogin() {
        LoginPage loginPage = new LoginPage();
        loginPage.login("locked_out_user", ConfigReader.get("app.password"));

        Assert.assertTrue(loginPage.isErrorMessageDisplayed(), "Error message should be displayed");
        Assert.assertTrue(loginPage.getErrorMessage().toLowerCase().contains("locked"),
                "Error should mention locked");
    }

    @Test(description = "Verify user can logout successfully")
    public void testLogout() {
        LoginPage loginPage = new LoginPage();
        loginPage.login(ConfigReader.get("app.username"), ConfigReader.get("app.password"));

        HomePage homePage = new HomePage();
        Assert.assertTrue(homePage.isHomePageLoaded(), "Home page should be loaded");

        homePage.logout();
        Assert.assertTrue(loginPage.isLoginPageLoaded(), "Login page should be displayed after logout");
    }
}