package base;

import listeners.TestListener;
import org.openqa.selenium.WebDriver;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Listeners;
import utils.ConfigReader;
import utils.DriverManager;
import utils.LogUtils;

@Listeners(TestListener.class)
public class BaseTest {

    protected WebDriver driver;

    @BeforeMethod
    public void setUp() {
        driver = DriverManager.getDriver();
        driver.get(ConfigReader.get("app.url"));
        LogUtils.info(getClass(), "Navigated to: {}", ConfigReader.get("app.url"));
    }

    @AfterMethod
    public void tearDown(ITestResult result) {
        LogUtils.info(getClass(), "Test '{}' completed with status: {}",
                result.getMethod().getMethodName(),
                result.getStatus() == ITestResult.SUCCESS ? "PASS" :
                        result.getStatus() == ITestResult.FAILURE ? "FAIL" : "SKIP");
        DriverManager.quitDriver();
    }
}