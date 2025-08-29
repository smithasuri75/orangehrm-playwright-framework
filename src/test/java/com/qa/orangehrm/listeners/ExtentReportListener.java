package com.qa.orangehrm.listeners;

import com.qa.orangehrm.utils.ExtentManager;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

/**
 * ExtentReports listener for TestNG integration
 */
public class ExtentReportListener implements ITestListener {
    
    @Override
    public void onTestStart(ITestResult result) {
        // Test start is handled in BaseTest.beforeMethod()
    }
    
    @Override
    public void onTestSuccess(ITestResult result) {
        // Test success is handled in BaseTest.afterMethod()
    }
    
    @Override
    public void onTestFailure(ITestResult result) {
        // Test failure is handled in BaseTest.afterMethod()
    }
    
    @Override
    public void onTestSkipped(ITestResult result) {
        // Test skip is handled in BaseTest.afterMethod()
    }
    
    @Override
    public void onTestFailedButWithinSuccessPercentage(ITestResult result) {
        // This is handled in BaseTest.afterMethod()
    }
    
    @Override
    public void onStart(ITestContext context) {
        // Test context start
        ExtentManager.logInfo("Test context started: " + context.getName());
    }
    
    @Override
    public void onFinish(ITestContext context) {
        // Test context finish
        ExtentManager.logInfo("Test context finished: " + context.getName());
        
        // Flush reports after each test context
        ExtentManager.flushReports();
    }
}
