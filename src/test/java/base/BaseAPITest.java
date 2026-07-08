package base;

import listeners.TestListener;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.Listeners;
import utils.LogUtils;

@Listeners(TestListener.class)
public class BaseAPITest {

    @BeforeSuite
    public void apiSetup() {
        LogUtils.info(getClass(), "API base URI: {}", utils.ConfigReader.get("api.base.uri"));
    }
}