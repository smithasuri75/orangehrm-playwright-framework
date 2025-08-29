package com.qa.orangehrm.utils;

import com.microsoft.playwright.Page;
import com.microsoft.playwright.Locator;
import com.qa.orangehrm.constants.AppConstants;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.io.File;
import java.nio.file.Paths;
import java.text.SimpleDateFormat;
import java.util.Date;

/**
 * Screenshot utilities for test automation
 */
public class ScreenshotUtil {
    
    private static final Logger logger = LogManager.getLogger(ScreenshotUtil.class);
    
    /**
     * Take screenshot and save to specified path
     */
    public String takeScreenshot(Page page, String testName) {
        try {
            if (page == null) {
                logger.warn("Page is null, cannot take screenshot");
                return null;
            }
            
            // Create screenshots directory if it doesn't exist
            File screenshotsDir = new File(AppConstants.SCREENSHOT_PATH);
            if (!screenshotsDir.exists()) {
                screenshotsDir.mkdirs();
            }
            
            // Generate screenshot filename with timestamp
            String timestamp = new SimpleDateFormat("yyyy-MM-dd_HH-mm-ss-SSS").format(new Date());
            String screenshotName = testName + "_" + timestamp + ".png";
            String screenshotPath = AppConstants.SCREENSHOT_PATH + screenshotName;
            
            // Take screenshot
            page.screenshot(new Page.ScreenshotOptions().setPath(Paths.get(screenshotPath)));
            
            logger.info("Screenshot taken successfully: " + screenshotPath);
            return screenshotPath;
            
        } catch (Exception e) {
            logger.error("Error taking screenshot: " + e.getMessage());
            e.printStackTrace();
            return null;
        }
    }
    
    /**
     * Take full page screenshot
     */
    public String takeFullPageScreenshot(Page page, String testName) {
        try {
            if (page == null) {
                logger.warn("Page is null, cannot take full page screenshot");
                return null;
            }
            
            // Create screenshots directory if it doesn't exist
            File screenshotsDir = new File(AppConstants.SCREENSHOT_PATH);
            if (!screenshotsDir.exists()) {
                screenshotsDir.mkdirs();
            }
            
            // Generate screenshot filename with timestamp
            String timestamp = new SimpleDateFormat("yyyy-MM-dd_HH-mm-ss-SSS").format(new Date());
            String screenshotName = testName + "_FullPage_" + timestamp + ".png";
            String screenshotPath = AppConstants.SCREENSHOT_PATH + screenshotName;
            
            // Take full page screenshot
            page.screenshot(new Page.ScreenshotOptions()
                    .setPath(Paths.get(screenshotPath))
                    .setFullPage(true));
            
            logger.info("Full page screenshot taken successfully: " + screenshotPath);
            return screenshotPath;
            
        } catch (Exception e) {
            logger.error("Error taking full page screenshot: " + e.getMessage());
            e.printStackTrace();
            return null;
        }
    }
    
    /**
     * Take screenshot of specific element
     */
    public String takeElementScreenshot(Page page, String selector, String testName) {
        try {
            if (page == null) {
                logger.warn("Page is null, cannot take element screenshot");
                return null;
            }
            
            // Create screenshots directory if it doesn't exist
            File screenshotsDir = new File(AppConstants.SCREENSHOT_PATH);
            if (!screenshotsDir.exists()) {
                screenshotsDir.mkdirs();
            }
            
            // Generate screenshot filename with timestamp
            String timestamp = new SimpleDateFormat("yyyy-MM-dd_HH-mm-ss-SSS").format(new Date());
            String screenshotName = testName + "_Element_" + timestamp + ".png";
            String screenshotPath = AppConstants.SCREENSHOT_PATH + screenshotName;
            
            // Take element screenshot
            page.locator(selector).screenshot(new Locator.ScreenshotOptions()
                    .setPath(Paths.get(screenshotPath)));
            
            logger.info("Element screenshot taken successfully: " + screenshotPath);
            return screenshotPath;
            
        } catch (Exception e) {
            logger.error("Error taking element screenshot: " + e.getMessage());
            e.printStackTrace();
            return null;
        }
    }
    
    /**
     * Take screenshot with custom dimensions
     */
    public String takeScreenshotWithDimensions(Page page, String testName, int width, int height) {
        try {
            if (page == null) {
                logger.warn("Page is null, cannot take screenshot with custom dimensions");
                return null;
            }
            
            // Create screenshots directory if it doesn't exist
            File screenshotsDir = new File(AppConstants.SCREENSHOT_PATH);
            if (!screenshotsDir.exists()) {
                screenshotsDir.mkdirs();
            }
            
            // Generate screenshot filename with timestamp
            String timestamp = new SimpleDateFormat("yyyy-MM-dd_HH-mm-ss-SSS").format(new Date());
            String screenshotName = testName + "_" + width + "x" + height + "_" + timestamp + ".png";
            String screenshotPath = AppConstants.SCREENSHOT_PATH + screenshotName;
            
            // Take screenshot with custom dimensions
            page.screenshot(new Page.ScreenshotOptions()
                    .setPath(Paths.get(screenshotPath))
                    .setClip(0, 0, width, height));
            
            logger.info("Screenshot with custom dimensions taken successfully: " + screenshotPath);
            return screenshotPath;
            
        } catch (Exception e) {
            logger.error("Error taking screenshot with custom dimensions: " + e.getMessage());
            e.printStackTrace();
            return null;
        }
    }
    
    /**
     * Take screenshot on test failure
     */
    public String takeFailureScreenshot(Page page, String testName, String errorMessage) {
        try {
            if (page == null) {
                logger.warn("Page is null, cannot take failure screenshot");
                return null;
            }
            
            // Create screenshots directory if it doesn't exist
            File screenshotsDir = new File(AppConstants.SCREENSHOT_PATH);
            if (!screenshotsDir.exists()) {
                screenshotsDir.mkdirs();
            }
            
            // Generate screenshot filename with timestamp
            String timestamp = new SimpleDateFormat("yyyy-MM-dd_HH-mm-ss-SSS").format(new Date());
            String screenshotName = testName + "_FAILURE_" + timestamp + ".png";
            String screenshotPath = AppConstants.SCREENSHOT_PATH + screenshotName;
            
            // Take failure screenshot
            page.screenshot(new Page.ScreenshotOptions().setPath(Paths.get(screenshotPath)));
            
            logger.error("Failure screenshot taken: " + screenshotPath + " - Error: " + errorMessage);
            return screenshotPath;
            
        } catch (Exception e) {
            logger.error("Error taking failure screenshot: " + e.getMessage());
            e.printStackTrace();
            return null;
        }
    }
    
    /**
     * Take screenshot on test success
     */
    public String takeSuccessScreenshot(Page page, String testName) {
        try {
            if (page == null) {
                logger.warn("Page is null, cannot take success screenshot");
                return null;
            }
            
            // Create screenshots directory if it doesn't exist
            File screenshotsDir = new File(AppConstants.SCREENSHOT_PATH);
            if (!screenshotsDir.exists()) {
                screenshotsDir.mkdirs();
            }
            
            // Generate screenshot filename with timestamp
            String timestamp = new SimpleDateFormat("yyyy-MM-dd_HH-mm-ss-SSS").format(new Date());
            String screenshotName = testName + "_SUCCESS_" + timestamp + ".png";
            String screenshotPath = AppConstants.SCREENSHOT_PATH + screenshotName;
            
            // Take success screenshot
            page.screenshot(new Page.ScreenshotOptions().setPath(Paths.get(screenshotPath)));
            
            logger.info("Success screenshot taken: " + screenshotPath);
            return screenshotPath;
            
        } catch (Exception e) {
            logger.error("Error taking success screenshot: " + e.getMessage());
            e.printStackTrace();
            return null;
        }
    }
    
    /**
     * Clean up old screenshots (older than specified days)
     */
    public void cleanupOldScreenshots(int daysToKeep) {
        try {
            File screenshotsDir = new File(AppConstants.SCREENSHOT_PATH);
            if (!screenshotsDir.exists()) {
                return;
            }
            
            File[] screenshotFiles = screenshotsDir.listFiles((dir, name) -> name.toLowerCase().endsWith(".png"));
            if (screenshotFiles == null) {
                return;
            }
            
            long cutoffTime = System.currentTimeMillis() - (daysToKeep * 24L * 60L * 60L * 1000L);
            int deletedCount = 0;
            
            for (File file : screenshotFiles) {
                if (file.lastModified() < cutoffTime) {
                    if (file.delete()) {
                        deletedCount++;
                        logger.info("Deleted old screenshot: " + file.getName());
                    }
                }
            }
            
            logger.info("Cleanup completed. Deleted " + deletedCount + " old screenshots.");
            
        } catch (Exception e) {
            logger.error("Error during screenshot cleanup: " + e.getMessage());
            e.printStackTrace();
        }
    }
    
    /**
     * Get screenshot directory size in MB
     */
    public double getScreenshotDirectorySize() {
        try {
            File screenshotsDir = new File(AppConstants.SCREENSHOT_PATH);
            if (!screenshotsDir.exists()) {
                return 0.0;
            }
            
            long sizeInBytes = getDirectorySize(screenshotsDir);
            return (double) sizeInBytes / (1024 * 1024); // Convert to MB
            
        } catch (Exception e) {
            logger.error("Error calculating screenshot directory size: " + e.getMessage());
            return 0.0;
        }
    }
    
    /**
     * Calculate directory size recursively
     */
    private long getDirectorySize(File directory) {
        long size = 0;
        File[] files = directory.listFiles();
        
        if (files != null) {
            for (File file : files) {
                if (file.isFile()) {
                    size += file.length();
                } else if (file.isDirectory()) {
                    size += getDirectorySize(file);
                }
            }
        }
        
        return size;
    }
    
    /**
     * Check if screenshot file exists
     */
    public boolean screenshotExists(String screenshotPath) {
        if (screenshotPath == null || screenshotPath.trim().isEmpty()) {
            return false;
        }
        
        File screenshotFile = new File(screenshotPath);
        return screenshotFile.exists() && screenshotFile.isFile();
    }
    
    /**
     * Get screenshot file size in bytes
     */
    public long getScreenshotFileSize(String screenshotPath) {
        try {
            if (screenshotExists(screenshotPath)) {
                File screenshotFile = new File(screenshotPath);
                return screenshotFile.length();
            }
        } catch (Exception e) {
            logger.error("Error getting screenshot file size: " + e.getMessage());
        }
        return 0L;
    }
}
