package com.qa.orangehrm.base;

import com.qa.orangehrm.factory.DriverFactory;
import com.qa.orangehrm.utils.ExtentManager;
import com.qa.orangehrm.utils.ScreenshotUtil;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.testng.ITestContext;
import org.testng.ITestResult;
import org.testng.annotations.*;

/**
 * Base test class with common setup and teardown methods
 */
public class BaseTest {
    
    protected Logger logger;
    protected ScreenshotUtil screenshotUtil;
    
    public BaseTest() {
        // Initialize logger in constructor
        this.logger = LogManager.getLogger(this.getClass());
        this.screenshotUtil = new ScreenshotUtil();
    }
    
    @BeforeSuite(alwaysRun = true)
    public void beforeSuite(ITestContext context) {
        logger = LogManager.getLogger(this.getClass());
        screenshotUtil = new ScreenshotUtil();
        
        // Initialize ExtentReports
        ExtentManager.getInstance();
        
        logger.info("Test suite started: " + context.getSuite().getName());
        logger.info("Total test methods: " + context.getAllTestMethods().length);
    }
    
    @BeforeTest(alwaysRun = true)
    public void beforeTest(ITestContext context) {
        // Ensure logger is initialized
        if (logger == null) {
            logger = LogManager.getLogger(this.getClass());
        }
        logger.info("Test started: " + context.getCurrentXmlTest().getName());
    }
    
    @BeforeMethod(alwaysRun = true)
    public void beforeMethod(ITestResult result) {
        // Ensure logger is initialized
        if (logger == null) {
            logger = LogManager.getLogger(this.getClass());
        }
        
        String testName = result.getMethod().getMethodName();
        String testDescription = result.getMethod().getDescription();
        String testClass = result.getTestClass().getName();
        
        // Start ExtentReports test
        ExtentManager.startTest(testName, testDescription, testClass);
        
        // Initialize driver
        DriverFactory.initDriver();
        
        logger.info("Test method started: " + testName);
        logger.info("Test description: " + testDescription);
        logger.info("Test class: " + testClass);
        
        // Log test parameters if any
        Object[] parameters = result.getParameters();
        if (parameters != null && parameters.length > 0) {
            for (int i = 0; i < parameters.length; i++) {
                logger.info("Parameter " + i + ": " + parameters[i]);
            }
        }
    }
    
    @AfterMethod(alwaysRun = true)
    public void afterMethod(ITestResult result) {
        // Ensure logger is initialized
        if (logger == null) {
            logger = LogManager.getLogger(this.getClass());
        }
        
        String testName = result.getMethod().getMethodName();
        String testClass = result.getTestClass().getName();
        
        try {
            // Get test status
            int status = result.getStatus();
            String statusMessage = getStatusMessage(status);
            
            logger.info("Test method completed: " + testName + " with status: " + statusMessage);
            
            // Handle test results
            if (status == ITestResult.SUCCESS) {
                handleTestSuccess(result);
            } else if (status == ITestResult.FAILURE) {
                handleTestFailure(result);
            } else if (status == ITestResult.SKIP) {
                handleTestSkip(result);
            }
            
        } catch (Exception e) {
            logger.error("Error in afterMethod for test: " + testName, e);
            ExtentManager.logException(e);
        } finally {
            // End ExtentReports test
            ExtentManager.endTest();
            
            // Close driver
            DriverFactory.quitDriver();
        }
    }
    
    @AfterTest(alwaysRun = true)
    public void afterTest(ITestContext context) {
        // Ensure logger is initialized
        if (logger == null) {
            logger = LogManager.getLogger(this.getClass());
        }
        logger.info("Test completed: " + context.getCurrentXmlTest().getName());
    }
    
    @AfterSuite(alwaysRun = true)
    public void afterSuite(ITestContext context) {
        // Flush and close ExtentReports
        ExtentManager.flushReports();
        ExtentManager.closeReports();
        
        // Clean up old screenshots (keep last 7 days)
        screenshotUtil.cleanupOldScreenshots(7);
        
        logger.info("Test suite completed: " + context.getSuite().getName());
        logger.info("Total test methods executed: " + context.getPassedTests().size() + 
                   " passed, " + context.getFailedTests().size() + " failed, " + 
                   context.getSkippedTests().size() + " skipped");
    }
    
    /**
     * Handle successful test execution
     */
    private void handleTestSuccess(ITestResult result) {
        String testName = result.getMethod().getMethodName();
        
        try {
            // Take success screenshot
            String screenshotPath = screenshotUtil.takeSuccessScreenshot(
                DriverFactory.getPage(), testName);
            
            if (screenshotPath != null) {
                ExtentManager.addScreenshot(screenshotPath, "Success Screenshot");
            }
            
            ExtentManager.logPass("Test passed successfully: " + testName);
            
        } catch (Exception e) {
            logger.error("Error handling test success: " + e.getMessage());
        }
    }
    
    /**
     * Handle failed test execution
     */
    private void handleTestFailure(ITestResult result) {
        String testName = result.getMethod().getMethodName();
        Throwable throwable = result.getThrowable();
        
        try {
            // Take failure screenshot
            String errorMessage = throwable != null ? throwable.getMessage() : "Unknown error";
            String screenshotPath = screenshotUtil.takeFailureScreenshot(
                DriverFactory.getPage(), testName, errorMessage);
            
            if (screenshotPath != null) {
                ExtentManager.addScreenshot(screenshotPath, "Failure Screenshot");
            }
            
            // Log failure details
            ExtentManager.logFail("Test failed: " + testName);
            if (throwable != null) {
                ExtentManager.logException(throwable);
            }
            
            logger.error("Test failed: " + testName + " - Error: " + errorMessage);
            
        } catch (Exception e) {
            logger.error("Error handling test failure: " + e.getMessage());
        }
    }
    
    /**
     * Handle skipped test execution
     */
    private void handleTestSkip(ITestResult result) {
        String testName = result.getMethod().getMethodName();
        
        try {
            // Take skip screenshot
            String screenshotPath = screenshotUtil.takeScreenshot(
                DriverFactory.getPage(), testName + "_SKIP");
            
            if (screenshotPath != null) {
                ExtentManager.addScreenshot(screenshotPath, "Skip Screenshot");
            }
            
            ExtentManager.logSkip("Test skipped: " + testName);
            logger.info("Test skipped: " + testName);
            
        } catch (Exception e) {
            logger.error("Error handling test skip: " + e.getMessage());
        }
    }
    
    /**
     * Get status message from status code
     */
    private String getStatusMessage(int status) {
        switch (status) {
            case ITestResult.SUCCESS:
                return "SUCCESS";
            case ITestResult.FAILURE:
                return "FAILURE";
            case ITestResult.SKIP:
                return "SKIP";
            case ITestResult.SUCCESS_PERCENTAGE_FAILURE:
                return "SUCCESS_PERCENTAGE_FAILURE";
            case ITestResult.STARTED:
                return "STARTED";
            default:
                return "UNKNOWN";
        }
    }
    
    /**
     * Wait for specified time
     */
    protected void wait(int milliseconds) {
        try {
            Thread.sleep(milliseconds);
            logger.info("Waited for " + milliseconds + " milliseconds");
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            logger.error("Wait interrupted: " + e.getMessage());
        }
    }
    
    /**
     * Log test step
     */
    protected void logTestStep(String step) {
        logger.info("Test Step: " + step);
        ExtentManager.logInfo("Step: " + step);
    }
    
    /**
     * Log test data
     */
    protected void logTestData(String data) {
        logger.info("Test Data: " + data);
        ExtentManager.logInfo("Data: " + data);
    }
    
    /**
     * Log assertion
     */
    protected void logAssertion(String assertion) {
        logger.info("Assertion: " + assertion);
        ExtentManager.logInfo("Assertion: " + assertion);
    }
    
    /**
     * Take screenshot for current test
     */
    protected String takeTestScreenshot(String description) {
        try {
            String testName = getCurrentTestName();
            String screenshotPath = screenshotUtil.takeScreenshot(
                DriverFactory.getPage(), testName + "_" + description);
            
            if (screenshotPath != null) {
                ExtentManager.addScreenshot(screenshotPath, description + " Screenshot");
            }
            
            return screenshotPath;
            
        } catch (Exception e) {
            logger.error("Error taking test screenshot: " + e.getMessage());
            return null;
        }
    }
    
    /**
     * Get current test name
     */
    private String getCurrentTestName() {
        try {
            // Try to get from TestNG context
            return org.testng.Reporter.getCurrentTestResult().getMethod().getMethodName();
        } catch (Exception e) {
            return "UnknownTest";
        }
    }
    
    /**
     * Check if test is running in parallel
     */
    protected boolean isParallelExecution() {
        try {
            return org.testng.Reporter.getCurrentTestResult().getTestContext()
                    .getCurrentXmlTest().getSuite().getParallel() != null;
        } catch (Exception e) {
            return false;
        }
    }
    
    /**
     * Get test execution thread ID
     */
    protected long getTestThreadId() {
        return Thread.currentThread().getId();
    }
}
