package com.qa.orangehrm.pages;

import com.microsoft.playwright.*;
import com.microsoft.playwright.options.WaitForSelectorState;
import com.microsoft.playwright.options.LoadState;
import com.qa.orangehrm.factory.DriverFactory;
import com.qa.orangehrm.utils.ScreenshotUtil;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.nio.file.Paths;

/**
 * Base page with common methods for all page objects
 */
public class BasePage {
    
    protected Page page;
    protected Logger logger;
    protected ScreenshotUtil screenshotUtil;
    
    public BasePage() {
        this.page = DriverFactory.getPage();
        this.logger = LogManager.getLogger(this.getClass());
        this.screenshotUtil = new ScreenshotUtil();
    }
    
    /**
     * Wait for element to be visible
     */
    protected void waitForElementVisible(String selector) {
        try {
            page.waitForSelector(selector, new Page.WaitForSelectorOptions().setState(WaitForSelectorState.VISIBLE));
            logger.info("Element is visible: " + selector);
        } catch (Exception e) {
            logger.error("Element not visible: " + selector + " - " + e.getMessage());
            throw e;
        }
    }
    
    /**
     * Wait for element to be present in DOM
     */
    protected void waitForElementPresent(String selector) {
        try {
            page.waitForSelector(selector);
            logger.info("Element is present: " + selector);
        } catch (Exception e) {
            logger.error("Element not present: " + selector + " - " + e.getMessage());
            throw e;
        }
    }
    
    /**
     * Click on element
     */
    protected void click(String selector) {
        try {
            waitForElementVisible(selector);
            page.click(selector);
            logger.info("Clicked on element: " + selector);
        } catch (Exception e) {
            logger.error("Failed to click on element: " + selector + " - " + e.getMessage());
            throw e;
        }
    }
    
    /**
     * Click on element with text
     */
    protected void clickByText(String text) {
        try {
            page.click("text=" + text);
            logger.info("Clicked on element with text: " + text);
        } catch (Exception e) {
            logger.error("Failed to click on element with text: " + text + " - " + e.getMessage());
            throw e;
        }
    }
    
    /**
     * Type text into input field
     */
    protected void type(String selector, String text) {
        try {
            waitForElementVisible(selector);
            page.fill(selector, text);
            logger.info("Typed text '" + text + "' into element: " + selector);
        } catch (Exception e) {
            logger.error("Failed to type text into element: " + selector + " - " + e.getMessage());
            throw e;
        }
    }
    
    /**
     * Clear input field and type text
     */
    protected void clearAndType(String selector, String text) {
        try {
            waitForElementVisible(selector);
            page.fill(selector, "");
            page.fill(selector, text);
            logger.info("Cleared and typed text '" + text + "' into element: " + selector);
        } catch (Exception e) {
            logger.error("Failed to clear and type text into element: " + selector + " - " + e.getMessage());
            throw e;
        }
    }
    
    /**
     * Get text from element
     */
    protected String getText(String selector) {
        try {
            waitForElementVisible(selector);
            String text = page.textContent(selector);
            logger.info("Got text from element: " + selector + " - " + text);
            return text;
        } catch (Exception e) {
            logger.error("Failed to get text from element: " + selector + " - " + e.getMessage());
            throw e;
        }
    }
    
    /**
     * Get text from element by text content
     */
    protected String getTextByText(String text) {
        try {
            String elementText = page.textContent("text=" + text);
            logger.info("Got text from element with text: " + text + " - " + elementText);
            return elementText;
        } catch (Exception e) {
            logger.error("Failed to get text from element with text: " + text + " - " + e.getMessage());
            throw e;
        }
    }
    
    /**
     * Check if element is visible
     */
    protected boolean isElementVisible(String selector) {
        try {
            return page.isVisible(selector);
        } catch (Exception e) {
            logger.error("Failed to check visibility of element: " + selector + " - " + e.getMessage());
            return false;
        }
    }
    
    /**
     * Check if element is present
     */
    protected boolean isElementPresent(String selector) {
        try {
            return page.querySelector(selector) != null;
        } catch (Exception e) {
            logger.error("Failed to check presence of element: " + selector + " - " + e.getMessage());
            return false;
        }
    }
    
    /**
     * Wait for page to load
     */
    protected void waitForPageLoad() {
        try {
            page.waitForLoadState(LoadState.NETWORKIDLE);
            logger.info("Page loaded successfully");
        } catch (Exception e) {
            logger.error("Failed to wait for page load: " + e.getMessage());
            throw e;
        }
    }
    
    /**
     * Wait for specific load state
     */
    protected void waitForLoadState(LoadState loadState) {
        try {
            page.waitForLoadState(loadState);
            logger.info("Page reached load state: " + loadState);
        } catch (Exception e) {
            logger.error("Failed to reach load state: " + loadState + " - " + e.getMessage());
            throw e;
        }
    }
    
    /**
     * Get page title
     */
    protected String getPageTitle() {
        try {
            String title = page.title();
            logger.info("Page title: " + title);
            return title;
        } catch (Exception e) {
            logger.error("Failed to get page title: " + e.getMessage());
            throw e;
        }
    }
    
    /**
     * Get current URL
     */
    public String getCurrentUrl() {
        try {
            String url = page.url();
            logger.info("Current URL: " + url);
            return url;
        } catch (Exception e) {
            logger.error("Failed to get current URL: " + e.getMessage());
            throw e;
        }
    }
    
    /**
     * Navigate to URL
     */
    protected void navigateTo(String url) {
        try {
            page.navigate(url);
            waitForPageLoad();
            logger.info("Navigated to URL: " + url);
        } catch (Exception e) {
            logger.error("Failed to navigate to URL: " + url + " - " + e.getMessage());
            throw e;
        }
    }
    
    /**
     * Take screenshot
     */
    protected String takeScreenshot(String testName) {
        try {
            return screenshotUtil.takeScreenshot(page, testName);
        } catch (Exception e) {
            logger.error("Failed to take screenshot: " + e.getMessage());
            return null;
        }
    }
    
    /**
     * Hover over element
     */
    protected void hover(String selector) {
        try {
            waitForElementVisible(selector);
            page.hover(selector);
            logger.info("Hovered over element: " + selector);
        } catch (Exception e) {
            logger.error("Failed to hover over element: " + selector + " - " + e.getMessage());
            throw e;
        }
    }
    
    /**
     * Select option from dropdown
     */
    protected void selectOption(String selector, String value) {
        try {
            waitForElementVisible(selector);
            page.selectOption(selector, value);
            logger.info("Selected option '" + value + "' from dropdown: " + selector);
        } catch (Exception e) {
            logger.error("Failed to select option from dropdown: " + selector + " - " + e.getMessage());
            throw e;
        }
    }
    
    /**
     * Check checkbox
     */
    protected void check(String selector) {
        try {
            waitForElementVisible(selector);
            page.check(selector);
            logger.info("Checked checkbox: " + selector);
        } catch (Exception e) {
            logger.error("Failed to check checkbox: " + selector + " - " + e.getMessage());
            throw e;
        }
    }
    
    /**
     * Uncheck checkbox
     */
    protected void uncheck(String selector) {
        try {
            waitForElementVisible(selector);
            page.uncheck(selector);
            logger.info("Unchecked checkbox: " + selector);
        } catch (Exception e) {
            logger.error("Failed to uncheck checkbox: " + selector + " - " + e.getMessage());
            throw e;
        }
    }
    
    /**
     * Refresh the current page
     */
    public void refreshPage() {
        try {
            page.reload();
            waitForPageLoad();
            logger.info("Page refreshed successfully");
        } catch (Exception e) {
            logger.error("Failed to refresh page: " + e.getMessage());
            throw e;
        }
    }
    
    /**
     * Wait for specified time
     */
    protected void wait(int milliseconds) {
        try {
            page.waitForTimeout(milliseconds);
            logger.info("Waited for " + milliseconds + " milliseconds");
        } catch (Exception e) {
            logger.error("Failed to wait: " + e.getMessage());
        }
    }
}
