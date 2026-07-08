package dataproviders;

import org.testng.annotations.DataProvider;
import pojo.CartItem;
import pojo.User;
import utils.ConfigReader;
import utils.ExcelUtils;

import java.util.List;
import java.util.Map;

public class TestDataProvider {

    @DataProvider(name = "valid-login")
    public static Object[][] validLoginData() {
        return new Object[][]{
                {ConfigReader.get("app.username"), ConfigReader.get("app.password")}
        };
    }

    @DataProvider(name = "invalid-login")
    public static Object[][] invalidLoginData() {
        return new Object[][]{
                {"invalid_user", "wrong_password"},
                {"", "secret_sauce"},
                {"standard_user", ""},
                {"locked_out_user", "secret_sauce"}
        };
    }

    @DataProvider(name = "checkout-info")
    public static Object[][] checkoutData() {
        return new Object[][]{
                {"John", "Doe", "12345"},
                {"Jane", "Smith", "67890"}
        };
    }

    @DataProvider(name = "product-names")
    public static Object[][] productNames() {
        return new Object[][]{
                {"Sauce Labs Backpack"},
                {"Sauce Labs Bike Light"},
                {"Sauce Labs Bolt T-Shirt"}
        };
    }

    @DataProvider(name = "api-user")
    public static Object[][] apiUserData() {
        return new Object[][]{
                {new User("johndoe", "password123", "John", "Doe", "john@example.com")}
        };
    }

    @DataProvider(name = "api-cart-item")
    public static Object[][] apiCartItemData() {
        return new Object[][]{
                {1, List.of(new CartItem(1, 2), new CartItem(2, 1))}
        };
    }

    @DataProvider(name = "excel-login")
    public static Object[][] excelLoginData() {
        List<Map<String, String>> data = ExcelUtils.getTestData(
                "src/test/resources/testdata/TestData.xlsx", "LoginData");
        return data.stream()
                .map(row -> new Object[]{row.get("username"), row.get("password"), row.get("expected")})
                .toArray(Object[][]::new);
    }
}