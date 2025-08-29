package com.qa.orangehrm.constants;

/**
 * Application constants and expected data for OrangeHRM
 */
public class AppConstants {
    
    // Application URLs
    public static final String BASE_URL = "https://opensource-demo.orangehrmlive.com";
    public static final String LOGIN_URL = BASE_URL + "/web/index.php/auth/login";
    public static final String DASHBOARD_URL = BASE_URL + "/web/index.php/dashboard/index";
    
    // Login Credentials
    public static final String DEFAULT_USERNAME = "Admin";
    public static final String DEFAULT_PASSWORD = "admin123";
    
    // Expected Page Titles
    public static final String LOGIN_PAGE_TITLE = "OrangeHRM";
    public static final String DASHBOARD_PAGE_TITLE = "OrangeHRM";
    
    // Expected Text Elements
    public static final String LOGIN_PANEL_HEADER = "Login";
    public static final String DASHBOARD_WELCOME_MESSAGE = "Welcome";
    public static final String LOGIN_ERROR_MESSAGE = "Invalid credentials";
    
    // Timeouts
    public static final int DEFAULT_TIMEOUT = 10;
    public static final int SHORT_TIMEOUT = 5;
    public static final int LONG_TIMEOUT = 20;
    
    // Browser Configuration
    public static final String DEFAULT_BROWSER = "chromium";
    public static final boolean HEADLESS_MODE = false;
    public static final int SLOW_MO = 1000;
    
    // Test Data
    public static final String INVALID_USERNAME = "InvalidUser";
    public static final String INVALID_PASSWORD = "InvalidPass";
    
    // File Paths
    public static final String SCREENSHOT_PATH = "screenshots/";
    public static final String EXTENT_REPORT_PATH = "test-output/ExtentReport.html";
    public static final String CONFIG_FILE_PATH = "src/test/resources/config/config.properties";
    
    // Test Categories
    public static final String SMOKE_TEST = "smoke";
    public static final String REGRESSION_TEST = "regression";
    public static final String SANITY_TEST = "sanity";
}
