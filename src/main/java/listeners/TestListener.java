package listeners;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;
import utils.ConfigReader;
import utils.DriverManager;
import utils.LogUtils;

import java.util.Base64;

public class TestListener implements ITestListener {

    private static ExtentReports extent;
    private static final ThreadLocal<ExtentTest> extentTest = new ThreadLocal<>();

    @Override
    public void onStart(ITestContext context) {
        ExtentSparkReporter sparkReporter = new ExtentSparkReporter(
                ConfigReader.get("extent.report.path", "test-output/ExtentReport.html"));
        sparkReporter.config().setTheme(Theme.DARK);
        sparkReporter.config().setDocumentTitle("E2E Test Automation Report");
        sparkReporter.config().setReportName("E-Commerce Test Suite");
        sparkReporter.config().setTimeStampFormat("yyyy-MM-dd HH:mm:ss");

        extent = new ExtentReports();
        extent.attachReporter(sparkReporter);
        extent.setSystemInfo("OS", System.getProperty("os.name"));
        extent.setSystemInfo("Java Version", System.getProperty("java.version"));
        extent.setSystemInfo("Browser", ConfigReader.get("browser"));
        extent.setSystemInfo("Environment", ConfigReader.get("app.url"));

        LogUtils.info(getClass(), "Test suite started: {}", context.getName());
    }

    @Override
    public void onFinish(ITestContext context) {
        if (extent != null) {
            extent.flush();
        }
        LogUtils.info(getClass(), "Test suite finished: {}", context.getName());
    }

    @Override
    public void onTestStart(ITestResult result) {
        ExtentTest test = extent.createTest(result.getMethod().getMethodName(),
                result.getMethod().getDescription());
        extentTest.set(test);
        LogUtils.info(getClass(), "Test started: {}", result.getMethod().getMethodName());
    }

    @Override
    public void onTestSuccess(ITestResult result) {
        extentTest.get().log(Status.PASS, "Test passed");
        LogUtils.info(getClass(), "Test passed: {}", result.getMethod().getMethodName());
    }

    @Override
    public void onTestFailure(ITestResult result) {
        extentTest.get().log(Status.FAIL, "Test failed: " + result.getThrowable());

        boolean screenshotOnFailure = ConfigReader.getBoolean("screenshot.on.failure");
        if (screenshotOnFailure) {
            try {
                WebDriver driver = DriverManager.getDriver();
                String base64Screenshot = ((TakesScreenshot) driver).getScreenshotAs(OutputType.BASE64);
                extentTest.get().addScreenCaptureFromBase64String(base64Screenshot, "Failure Screenshot");
            } catch (Exception e) {
                LogUtils.error(getClass(), "Failed to capture screenshot", e);
            }
        }

        LogUtils.error(getClass(), "Test failed: {}", result.getMethod().getMethodName(), result.getThrowable());
    }

    @Override
    public void onTestSkipped(ITestResult result) {
        extentTest.get().log(Status.SKIP, "Test skipped");
        LogUtils.warn(getClass(), "Test skipped: {}", result.getMethod().getMethodName());
    }

    public static ExtentTest getExtentTest() {
        return extentTest.get();
    }
}