package listeners;

import org.testng.IRetryAnalyzer;
import org.testng.ITestResult;
import utils.LogUtils;

public class RetryAnalyzer implements IRetryAnalyzer {

    private int retryCount = 0;
    private static final int MAX_RETRY_COUNT = 2;

    @Override
    public boolean retry(ITestResult result) {
        if (retryCount < MAX_RETRY_COUNT) {
            retryCount++;
            LogUtils.info(getClass(), "Retrying test '{}' for the {}/{} time",
                    result.getMethod().getMethodName(), retryCount, MAX_RETRY_COUNT);
            return true;
        }
        return false;
    }
}