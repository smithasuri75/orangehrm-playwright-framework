package com.qa.orangehrm.listeners;

import com.qa.orangehrm.factory.DriverFactory;
import com.qa.orangehrm.utils.ExtentManager;
import com.qa.orangehrm.utils.ScreenshotUtil;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

/**
 * Screenshot listener for automatic screenshot capture
 */
public class ScreenshotListener implements ITestListener {
    
    private ScreenshotUtil screenshotUtil;
    
    public ScreenshotListener() {
        this.screenshotUtil = new ScreenshotUtil();
    }
    
    @Override
    public void onTestStart(ITestResult result) {
        // Screenshot capture is handled in BaseTest
    }
    
    @Override
    public void onTestSuccess(ITestResult result) {
        // Screenshot capture is handled in BaseTest
    }
    
    @Override
    public void onTestFailure(ITestResult result) {
        // Screenshot capture is handled in BaseTest
    }
    
    @Override
    public void onTestSkipped(ITestResult result) {
        // Screenshot capture is handled in BaseTest
    }
    
    @Override
    public void onTestFailedButWithinSuccessPercentage(ITestResult result) {
        // Screenshot capture is handled in BaseTest
    }
    
    @Override
    public void onStart(ITestContext context) {
        // Take screenshot at test context start
        try {
            if (DriverFactory.getPage() != null) {
                String screenshotPath = screenshotUtil.takeScreenshot(
                    DriverFactory.getPage(), 
                    "TestContext_Start_" + context.getName()
                );
                
                if (screenshotPath != null) {
                    ExtentManager.addScreenshot(screenshotPath, "Test Context Start Screenshot");
                }
            }
        } catch (Exception e) {
            // Log error but don't fail the test
            System.err.println("Error taking context start screenshot: " + e.getMessage());
        }
    }
    
    @Override
    public void onFinish(ITestContext context) {
        // Take screenshot at test context finish
        try {
            if (DriverFactory.getPage() != null) {
                String screenshotPath = screenshotUtil.takeScreenshot(
                    DriverFactory.getPage(), 
                    "TestContext_Finish_" + context.getName()
                );
                
                if (screenshotPath != null) {
                    ExtentManager.addScreenshot(screenshotPath, "Test Context Finish Screenshot");
                }
            }
        } catch (Exception e) {
            // Log error but don't fail the test
            System.err.println("Error taking context finish screenshot: " + e.getMessage());
        }
    }
}
