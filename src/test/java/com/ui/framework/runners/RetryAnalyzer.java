package com.ui.framework.runners;

import org.testng.IRetryAnalyzer;
import org.testng.ITestResult;
import com.ui.framework.config.ConfigManager;

public class RetryAnalyzer implements IRetryAnalyzer {

    private int retryCount = 0;
    // Set the maximum number of times to retry a failed test dynamically from configuration
    private static final int MAX_RETRY_COUNT = ConfigManager.getMaxRetryCount();

    @Override
    public boolean retry(ITestResult result) {
        if (!result.isSuccess() && retryCount < MAX_RETRY_COUNT) {
            retryCount++;
            System.out.println("Retrying test " + result.getName() + " with status " + result.getStatus() + " for the " + retryCount + " time.");
            return true; // Tells TestNG to retry the test
        }
        return false; // Tells TestNG to stop retrying
    }
}