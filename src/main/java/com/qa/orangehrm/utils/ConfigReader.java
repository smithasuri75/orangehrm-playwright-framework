package com.qa.orangehrm.utils;

import com.qa.orangehrm.constants.AppConstants;

import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

/**
 * Configuration file reader utility
 */
public class ConfigReader {
    
    private Properties properties;
    private static ConfigReader instance;
    
    private ConfigReader() {
        properties = new Properties();
        loadProperties();
    }
    
    /**
     * Get singleton instance
     */
    public static ConfigReader getInstance() {
        if (instance == null) {
            instance = new ConfigReader();
        }
        return instance;
    }
    
    /**
     * Load properties from config file
     */
    private void loadProperties() {
        try {
            // Try to load from the specified config path first
            InputStream inputStream = new FileInputStream(AppConstants.CONFIG_FILE_PATH);
            properties.load(inputStream);
            inputStream.close();
        } catch (IOException e) {
            // If file not found, try to load from classpath
            try {
                InputStream inputStream = getClass().getClassLoader().getResourceAsStream("config.properties");
                if (inputStream != null) {
                    properties.load(inputStream);
                    inputStream.close();
                } else {
                    // Load default properties if no config file found
                    loadDefaultProperties();
                }
            } catch (IOException ex) {
                System.err.println("Error loading properties from classpath: " + ex.getMessage());
                loadDefaultProperties();
            }
        }
    }
    
    /**
     * Load default properties
     */
    private void loadDefaultProperties() {
        properties.setProperty("browser", AppConstants.DEFAULT_BROWSER);
        properties.setProperty("headless", String.valueOf(AppConstants.HEADLESS_MODE));
        properties.setProperty("slowMo", String.valueOf(AppConstants.SLOW_MO));
        properties.setProperty("timeout", String.valueOf(AppConstants.DEFAULT_TIMEOUT));
        properties.setProperty("baseUrl", AppConstants.BASE_URL);
        properties.setProperty("username", AppConstants.DEFAULT_USERNAME);
        properties.setProperty("password", AppConstants.DEFAULT_PASSWORD);
        properties.setProperty("implicitWait", "10");
        properties.setProperty("pageLoadTimeout", "30");
        properties.setProperty("screenshotPath", AppConstants.SCREENSHOT_PATH);
        properties.setProperty("extentReportPath", AppConstants.EXTENT_REPORT_PATH);
        properties.setProperty("videoRecording", "true");
        properties.setProperty("retryCount", "1");
        properties.setProperty("parallelExecution", "false");
        properties.setProperty("threadCount", "1");
        System.out.println("Loaded default properties");
    }
    
    /**
     * Get property value
     */
    public String getProperty(String key) {
        return properties.getProperty(key);
    }
    
    /**
     * Get property value with default
     */
    public String getProperty(String key, String defaultValue) {
        return properties.getProperty(key, defaultValue);
    }
    
    /**
     * Get integer property value
     */
    public int getIntProperty(String key) {
        try {
            return Integer.parseInt(properties.getProperty(key));
        } catch (NumberFormatException e) {
            return 0;
        }
    }
    
    /**
     * Get integer property value with default
     */
    public int getIntProperty(String key, int defaultValue) {
        try {
            return Integer.parseInt(properties.getProperty(key, String.valueOf(defaultValue)));
        } catch (NumberFormatException e) {
            return defaultValue;
        }
    }
    
    /**
     * Get boolean property value
     */
    public boolean getBooleanProperty(String key) {
        return Boolean.parseBoolean(properties.getProperty(key));
    }
    
    /**
     * Get boolean property value with default
     */
    public boolean getBooleanProperty(String key, boolean defaultValue) {
        return Boolean.parseBoolean(properties.getProperty(key, String.valueOf(defaultValue)));
    }
    
    /**
     * Get long property value
     */
    public long getLongProperty(String key) {
        try {
            return Long.parseLong(properties.getProperty(key));
        } catch (NumberFormatException e) {
            return 0L;
        }
    }
    
    /**
     * Get long property value with default
     */
    public long getLongProperty(String key, long defaultValue) {
        try {
            return Long.parseLong(properties.getProperty(key, String.valueOf(defaultValue)));
        } catch (NumberFormatException e) {
            return defaultValue;
        }
    }
    
    /**
     * Get double property value
     */
    public double getDoubleProperty(String key) {
        try {
            return Double.parseDouble(properties.getProperty(key));
        } catch (NumberFormatException e) {
            return 0.0;
        }
    }
    
    /**
     * Get double property value with default
     */
    public double getDoubleProperty(String key, double defaultValue) {
        try {
            return Double.parseDouble(properties.getProperty(key, String.valueOf(defaultValue)));
        } catch (NumberFormatException e) {
            return defaultValue;
        }
    }
    
    /**
     * Set property value
     */
    public void setProperty(String key, String value) {
        properties.setProperty(key, value);
    }
    
    /**
     * Check if property exists
     */
    public boolean hasProperty(String key) {
        return properties.containsKey(key);
    }
    
    /**
     * Get all property names
     */
    public String[] getPropertyNames() {
        return properties.keySet().toArray(new String[0]);
    }
    
    /**
     * Get browser type
     */
    public String getBrowser() {
        return getProperty("browser", AppConstants.DEFAULT_BROWSER);
    }
    
    /**
     * Get headless mode setting
     */
    public boolean isHeadless() {
        return getBooleanProperty("headless", AppConstants.HEADLESS_MODE);
    }
    
    /**
     * Get slow motion setting
     */
    public int getSlowMo() {
        return getIntProperty("slowMo", AppConstants.SLOW_MO);
    }
    
    /**
     * Get timeout setting
     */
    public int getTimeout() {
        return getIntProperty("timeout", AppConstants.DEFAULT_TIMEOUT);
    }
    
    /**
     * Get base URL
     */
    public String getBaseUrl() {
        return getProperty("baseUrl", AppConstants.BASE_URL);
    }
    
    /**
     * Get username
     */
    public String getUsername() {
        return getProperty("username", AppConstants.DEFAULT_USERNAME);
    }
    
    /**
     * Get password
     */
    public String getPassword() {
        return getProperty("password", AppConstants.DEFAULT_PASSWORD);
    }
    
    /**
     * Get screenshot path
     */
    public String getScreenshotPath() {
        return getProperty("screenshotPath", AppConstants.SCREENSHOT_PATH);
    }
    
    /**
     * Get extent report path
     */
    public String getExtentReportPath() {
        return getProperty("extentReportPath", AppConstants.EXTENT_REPORT_PATH);
    }
    
    /**
     * Get retry count
     */
    public int getRetryCount() {
        return getIntProperty("retryCount", 1);
    }
    
    /**
     * Check if parallel execution is enabled
     */
    public boolean isParallelExecution() {
        return getBooleanProperty("parallelExecution", false);
    }
    
    /**
     * Get thread count
     */
    public int getThreadCount() {
        return getIntProperty("threadCount", 1);
    }
    
    /**
     * Check if video recording is enabled
     */
    public boolean isVideoRecordingEnabled() {
        return getBooleanProperty("videoRecording", true);
    }
    
    /**
     * Reload properties from file
     */
    public void reloadProperties() {
        properties.clear();
        loadProperties();
    }
}
