package com.qa.orangehrm.utils;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;
import com.qa.orangehrm.constants.AppConstants;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.io.File;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;

/**
 * ExtentReports management utility
 */
public class ExtentManager {
    
    private static ExtentReports extent;
    private static Map<Long, ExtentTest> extentTestMap = new HashMap<>();
    private static Logger logger = LogManager.getLogger(ExtentManager.class);
    
    /**
     * Initialize ExtentReports
     */
    public static ExtentReports getInstance() {
        if (extent == null) {
            createInstance();
        }
        return extent;
    }
    
    /**
     * Create ExtentReports instance
     */
    private static void createInstance() {
        try {
            // Create reports directory if it doesn't exist
            File reportsDir = new File("test-output");
            if (!reportsDir.exists()) {
                reportsDir.mkdirs();
            }
            
            // Create ExtentReports instance
            extent = new ExtentReports();
            
            // Create timestamp for report name
            String timestamp = new SimpleDateFormat("yyyy-MM-dd_HH-mm-ss").format(new Date());
            String reportPath = "test-output/ExtentReport_" + timestamp + ".html";
            
            // Configure ExtentSparkReporter
            ExtentSparkReporter sparkReporter = new ExtentSparkReporter(reportPath);
            sparkReporter.config().setTheme(Theme.STANDARD);
            sparkReporter.config().setDocumentTitle("OrangeHRM Test Automation Report");
            sparkReporter.config().setReportName("OrangeHRM Test Execution Report");
            sparkReporter.config().setTimeStampFormat("EEEE, MMMM dd, yyyy, hh:mm a '('zzz')'");
            sparkReporter.config().setEncoding("utf-8");
            
            // Set report configuration
            extent.setSystemInfo("Application", "OrangeHRM");
            extent.setSystemInfo("URL", AppConstants.BASE_URL);
            extent.setSystemInfo("Username", AppConstants.DEFAULT_USERNAME);
            extent.setSystemInfo("Browser", AppConstants.DEFAULT_BROWSER);
            extent.setSystemInfo("OS", System.getProperty("os.name"));
            extent.setSystemInfo("Java Version", System.getProperty("java.version"));
            extent.setSystemInfo("User", System.getProperty("user.name"));
            
            // Attach reporter
            extent.attachReporter(sparkReporter);
            
            logger.info("ExtentReports initialized successfully. Report path: " + reportPath);
            
        } catch (Exception e) {
            logger.error("Error initializing ExtentReports: " + e.getMessage());
            e.printStackTrace();
        }
    }
    
    /**
     * Start test
     */
    public static ExtentTest startTest(String testName, String description) {
        ExtentTest test = getInstance().createTest(testName, description);
        extentTestMap.put(Thread.currentThread().getId(), test);
        logger.info("Started test: " + testName);
        return test;
    }
    
    /**
     * Start test with category
     */
    public static ExtentTest startTest(String testName, String description, String category) {
        ExtentTest test = getInstance().createTest(testName, description);
        test.assignCategory(category);
        extentTestMap.put(Thread.currentThread().getId(), test);
        logger.info("Started test: " + testName + " with category: " + category);
        return test;
    }
    
    /**
     * Get current test
     */
    public static ExtentTest getCurrentTest() {
        return extentTestMap.get(Thread.currentThread().getId());
    }
    
    /**
     * End test
     */
    public static void endTest() {
        try {
            ExtentTest test = getCurrentTest();
            if (test != null) {
                getInstance().flush();
                extentTestMap.remove(Thread.currentThread().getId());
                logger.info("Ended test: " + test.getModel().getName());
            }
        } catch (Exception e) {
            logger.error("Error ending test: " + e.getMessage());
        }
    }
    
    /**
     * Log info message
     */
    public static void logInfo(String message) {
        try {
            ExtentTest test = getCurrentTest();
            if (test != null) {
                test.log(Status.INFO, message);
                logger.info(message);
            }
        } catch (Exception e) {
            logger.error("Error logging info message: " + e.getMessage());
        }
    }
    
    /**
     * Log pass message
     */
    public static void logPass(String message) {
        try {
            ExtentTest test = getCurrentTest();
            if (test != null) {
                test.log(Status.PASS, message);
                logger.info("PASS: " + message);
            }
        } catch (Exception e) {
            logger.error("Error logging pass message: " + e.getMessage());
        }
    }
    
    /**
     * Log fail message
     */
    public static void logFail(String message) {
        try {
            ExtentTest test = getCurrentTest();
            if (test != null) {
                test.log(Status.FAIL, message);
                logger.error("FAIL: " + message);
            }
        } catch (Exception e) {
            logger.error("Error logging fail message: " + e.getMessage());
        }
    }
    
    /**
     * Log warning message
     */
    public static void logWarning(String message) {
        try {
            ExtentTest test = getCurrentTest();
            if (test != null) {
                test.log(Status.WARNING, message);
                logger.warn("WARNING: " + message);
            }
        } catch (Exception e) {
            logger.error("Error logging warning message: " + e.getMessage());
        }
    }
    
    /**
     * Log skip message
     */
    public static void logSkip(String message) {
        try {
            ExtentTest test = getCurrentTest();
            if (test != null) {
                test.log(Status.SKIP, message);
                logger.info("SKIP: " + message);
            }
        } catch (Exception e) {
            logger.error("Error logging skip message: " + e.getMessage());
        }
    }
    
    /**
     * Log error message
     */
            public static void logError(String message) {
            try {
                ExtentTest test = getCurrentTest();
                if (test != null) {
                    test.log(Status.FAIL, message);
                    logger.error("ERROR: " + message);
                }
            } catch (Exception e) {
                logger.error("Error logging error message: " + e.getMessage());
            }
        }
    
    /**
     * Log exception
     */
    public static void logException(Throwable throwable) {
        try {
            ExtentTest test = getCurrentTest();
            if (test != null) {
                test.log(Status.FAIL, throwable);
                logger.error("Exception logged: " + throwable.getMessage());
            }
        } catch (Exception e) {
            logger.error("Error logging exception: " + e.getMessage());
        }
    }
    
    /**
     * Add screenshot to report
     */
    public static void addScreenshot(String screenshotPath, String title) {
        try {
            ExtentTest test = getCurrentTest();
            if (test != null && screenshotPath != null) {
                File screenshotFile = new File(screenshotPath);
                if (screenshotFile.exists()) {
                    test.addScreenCaptureFromPath(screenshotPath, title);
                    logger.info("Screenshot added to report: " + screenshotPath);
                } else {
                    logger.warn("Screenshot file not found: " + screenshotPath);
                }
            }
        } catch (Exception e) {
            logger.error("Error adding screenshot to report: " + e.getMessage());
        }
    }
    
    /**
     * Add system info
     */
    public static void addSystemInfo(String key, String value) {
        try {
            getInstance().setSystemInfo(key, value);
            logger.info("System info added: " + key + " = " + value);
        } catch (Exception e) {
            logger.error("Error adding system info: " + e.getMessage());
        }
    }
    
    /**
     * Add environment info
     */
    public static void addEnvironmentInfo(String key, String value) {
        try {
            getInstance().setSystemInfo(key, value);
            logger.info("Environment info added: " + key + " = " + value);
        } catch (Exception e) {
            logger.error("Error adding environment info: " + e.getMessage());
        }
    }
    
    /**
     * Flush reports
     */
    public static void flushReports() {
        try {
            if (extent != null) {
                extent.flush();
                logger.info("Reports flushed successfully");
            }
        } catch (Exception e) {
            logger.error("Error flushing reports: " + e.getMessage());
        }
    }
    
    /**
     * Close reports
     */
            public static void closeReports() {
            try {
                if (extent != null) {
                    extent.flush();
                    extent = null;
                    extentTestMap.clear();
                    logger.info("Reports closed successfully");
                }
            } catch (Exception e) {
                logger.error("Error closing reports: " + e.getMessage());
            }
        }
    
    /**
     * Get test count
     */
    public static int getTestCount() {
        return extentTestMap.size();
    }
    
    /**
     * Check if test is running
     */
    public static boolean isTestRunning() {
        return getCurrentTest() != null;
    }
}
