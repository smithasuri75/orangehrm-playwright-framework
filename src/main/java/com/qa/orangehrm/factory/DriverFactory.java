package com.qa.orangehrm.factory;

import com.microsoft.playwright.*;
import com.qa.orangehrm.constants.AppConstants;
import com.qa.orangehrm.utils.ConfigReader;

import java.nio.file.Paths;

/**
 * WebDriver factory and management for Playwright
 */
public class DriverFactory {
    
    private static Playwright playwright;
    private static Browser browser;
    private static BrowserContext context;
    private static Page page;
    private static ConfigReader configReader;
    
    /**
     * Initialize Playwright and browser
     */
    public static void initDriver() {
        try {
            configReader = ConfigReader.getInstance();
            
            // Initialize Playwright
            playwright = Playwright.create();
            
            // Get browser type from config or use default
            String browserType = configReader.getProperty("browser", AppConstants.DEFAULT_BROWSER);
            boolean headless = Boolean.parseBoolean(configReader.getProperty("headless", String.valueOf(AppConstants.HEADLESS_MODE)));
            int slowMo = Integer.parseInt(configReader.getProperty("slowMo", String.valueOf(AppConstants.SLOW_MO)));
            
            // Launch browser based on type
            switch (browserType.toLowerCase()) {
                case "chromium":
                    browser = playwright.chromium().launch(new BrowserType.LaunchOptions()
                            .setHeadless(headless)
                            .setSlowMo(slowMo));
                    break;
                case "firefox":
                    browser = playwright.firefox().launch(new BrowserType.LaunchOptions()
                            .setHeadless(headless)
                            .setSlowMo(slowMo));
                    break;
                case "webkit":
                    browser = playwright.webkit().launch(new BrowserType.LaunchOptions()
                            .setHeadless(headless)
                            .setSlowMo(slowMo));
                    break;
                default:
                    browser = playwright.chromium().launch(new BrowserType.LaunchOptions()
                            .setHeadless(headless)
                            .setSlowMo(slowMo));
            }
            
            // Create browser context
            context = browser.newContext(new Browser.NewContextOptions()
                    .setViewportSize(1920, 1080)
                    .setRecordVideoDir(Paths.get("videos/"))
                    .setRecordVideoSize(1920, 1080));
            
            // Create new page
            page = context.newPage();
            
            // Set default timeout
            page.setDefaultTimeout(Integer.parseInt(configReader.getProperty("timeout", String.valueOf(AppConstants.DEFAULT_TIMEOUT))) * 1000);
            
        } catch (Exception e) {
            System.err.println("Error initializing driver: " + e.getMessage());
            e.printStackTrace();
        }
    }
    
    /**
     * Get the current page instance
     */
    public static Page getPage() {
        if (page == null) {
            initDriver();
        }
        return page;
    }
    
    /**
     * Get the current browser context
     */
    public static BrowserContext getContext() {
        return context;
    }
    
    /**
     * Get the current browser instance
     */
    public static Browser getBrowser() {
        return browser;
    }
    
    /**
     * Navigate to a specific URL
     */
    public static void navigateTo(String url) {
        if (page != null) {
            page.navigate(url);
        }
    }
    
    /**
     * Close browser and cleanup resources
     */
    public static void quitDriver() {
        try {
            if (page != null) {
                page.close();
                page = null;
            }
            if (context != null) {
                context.close();
                context = null;
            }
            if (browser != null) {
                browser.close();
                browser = null;
            }
            if (playwright != null) {
                playwright.close();
                playwright = null;
            }
        } catch (Exception e) {
            System.err.println("Error closing driver: " + e.getMessage());
            e.printStackTrace();
        }
    }
    
    /**
     * Take screenshot and save to specified path
     */
    public static String takeScreenshot(String testName) {
        try {
            if (page != null) {
                String screenshotPath = AppConstants.SCREENSHOT_PATH + testName + "_" + System.currentTimeMillis() + ".png";
                page.screenshot(new Page.ScreenshotOptions().setPath(Paths.get(screenshotPath)));
                return screenshotPath;
            }
        } catch (Exception e) {
            System.err.println("Error taking screenshot: " + e.getMessage());
            e.printStackTrace();
        }
        return null;
    }
    
    /**
     * Refresh the current page
     */
    public static void refreshPage() {
        if (page != null) {
            page.reload();
        }
    }
    
    /**
     * Go back to previous page
     */
    public static void goBack() {
        if (page != null) {
            page.goBack();
        }
    }
    
    /**
     * Go forward to next page
     */
    public static void goForward() {
        if (page != null) {
            page.goForward();
        }
    }
}
