package com.qa.orangehrm.listeners;

import com.qa.orangehrm.utils.ConfigReader;
import org.testng.IRetryAnalyzer;
import org.testng.ITestResult;

/**
 * Test retry listener for TestNG
 */
public class TestRetryListener implements IRetryAnalyzer {
    
    private int retryCount = 0;
    private int maxRetryCount;
    
    public TestRetryListener() {
        // Get retry count from configuration
        ConfigReader configReader = ConfigReader.getInstance();
        this.maxRetryCount = configReader.getRetryCount();
    }
    
    @Override
    public boolean retry(ITestResult result) {
        if (retryCount < maxRetryCount) {
            retryCount++;
            return true;
        }
        return false;
    }
    
    /**
     * Get current retry count
     */
    public int getRetryCount() {
        return retryCount;
    }
    
    /**
     * Get maximum retry count
     */
    public int getMaxRetryCount() {
        return maxRetryCount;
    }
    
    /**
     * Reset retry count
     */
    public void resetRetryCount() {
        this.retryCount = 0;
    }
}
