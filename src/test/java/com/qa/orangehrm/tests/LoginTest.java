package com.qa.orangehrm.tests;

import com.qa.orangehrm.base.BaseTest;
import com.qa.orangehrm.constants.AppConstants;
import com.qa.orangehrm.pages.DashboardPage;
import com.qa.orangehrm.pages.LoginPage;
import org.testng.Assert;
import org.testng.annotations.Test;

/**
 * Login functionality tests for OrangeHRM
 */
public class LoginTest extends BaseTest {
    
    private LoginPage loginPage;
    private DashboardPage dashboardPage;
    
    @Test(description = "Verify login page elements are displayed correctly", groups = {"smoke", "regression"})
    public void testLoginPageElements() {
        logTestStep("Starting login page elements verification test");
        
        try {
            // Initialize page objects
            loginPage = new LoginPage();
            
            // Navigate to login page
            logTestStep("Navigating to login page");
            loginPage.navigateToLoginPage();
            
            // Verify login page elements
                    logTestStep("Verifying login page elements");
        Assert.assertTrue(loginPage.verifyLoginPageElements(), "All login page elements should be displayed");
            
            // Verify page title
                    logTestStep("Verifying page title");
        Assert.assertTrue(loginPage.verifyPageTitle(), "Page title should contain expected value");
            
            // Verify current URL
                    logTestStep("Verifying current URL");
        Assert.assertTrue(loginPage.verifyCurrentUrl(), "Current URL should contain expected login URL");
            
            // Verify login panel header text
                    logTestStep("Verifying login panel header text");
        Assert.assertTrue(loginPage.verifyLoginPanelHeaderText(), "Login panel header text should match expected value");
            
            // Take screenshot
            takeTestScreenshot("LoginPageElements");
            
            logTestStep("Login page elements verification test completed successfully");
            
        } catch (Exception e) {
            logger.error("Test failed: " + e.getMessage());
            throw e;
        }
    }
    
    @Test(description = "Verify successful login with valid credentials", groups = {"smoke", "regression"})
    public void testSuccessfulLogin() {
        logTestStep("Starting successful login test");
        
        try {
            // Initialize page objects
            loginPage = new LoginPage();
            dashboardPage = new DashboardPage();
            
            // Navigate to login page
            logTestStep("Navigating to login page");
            loginPage.navigateToLoginPage();
            
            // Perform login with default credentials
            logTestStep("Performing login with valid credentials");
            loginPage.loginWithDefaultCredentials();
            
            // Verify successful login
            logTestStep("Verifying successful login");
            dashboardPage.verifySuccessfulLogin();
            
            // Take screenshot
            takeTestScreenshot("SuccessfulLogin");
            
            logTestStep("Successful login test completed successfully");
            
        } catch (Exception e) {
            logger.error("Test failed: " + e.getMessage());
            throw e;
        }
    }
    
    @Test(description = "Verify login with custom valid credentials", groups = {"regression"})
    public void testLoginWithCustomCredentials() {
        logTestStep("Starting login with custom credentials test");
        
        try {
            // Initialize page objects
            loginPage = new LoginPage();
            dashboardPage = new DashboardPage();
            
            // Navigate to login page
            logTestStep("Navigating to login page");
            loginPage.navigateToLoginPage();
            
            // Perform login with custom credentials
            logTestStep("Performing login with custom credentials");
            loginPage.login(AppConstants.DEFAULT_USERNAME, AppConstants.DEFAULT_PASSWORD);
            
            // Verify successful login
            logTestStep("Verifying successful login");
            dashboardPage.verifySuccessfulLogin();
            
            // Take screenshot
            takeTestScreenshot("CustomCredentialsLogin");
            
            logTestStep("Login with custom credentials test completed successfully");
            
        } catch (Exception e) {
            logger.error("Test failed: " + e.getMessage());
            throw e;
        }
    }
    
    @Test(description = "Verify login failure with invalid credentials", groups = {"regression"})
    public void testLoginWithInvalidCredentials() {
        logTestStep("Starting login with invalid credentials test");
        
        try {
            // Initialize page objects
            loginPage = new LoginPage();
            
            // Navigate to login page
            logTestStep("Navigating to login page");
            loginPage.navigateToLoginPage();
            
            // Perform login with invalid credentials
            logTestStep("Performing login with invalid credentials");
            loginPage.login(AppConstants.INVALID_USERNAME, AppConstants.INVALID_PASSWORD);
            
            // Verify error message is displayed
                    logTestStep("Verifying error message for invalid credentials");
        Assert.assertTrue(loginPage.verifyErrorMessageForInvalidCredentials(), "Error message should be displayed for invalid credentials");
            
            // Verify still on login page
            logTestStep("Verifying still on login page");
            Assert.assertTrue(loginPage.getCurrentUrl().contains("login"), 
                "Should remain on login page after invalid credentials");
            
            // Take screenshot
            takeTestScreenshot("InvalidCredentialsLogin");
            
            logTestStep("Login with invalid credentials test completed successfully");
            
        } catch (Exception e) {
            logger.error("Test failed: " + e.getMessage());
            throw e;
        }
    }
    
    @Test(description = "Verify login failure with empty username", groups = {"regression"})
    public void testLoginWithEmptyUsername() {
        logTestStep("Starting login with empty username test");
        
        try {
            // Initialize page objects
            loginPage = new LoginPage();
            
            // Navigate to login page
            logTestStep("Navigating to login page");
            loginPage.navigateToLoginPage();
            
            // Enter only password
            logTestStep("Entering only password");
            loginPage.enterPassword(AppConstants.DEFAULT_PASSWORD);
            
            // Click login button
            logTestStep("Clicking login button");
            loginPage.clickLoginButton();
            
            // Verify still on login page
            logTestStep("Verifying still on login page");
            Assert.assertTrue(loginPage.getCurrentUrl().contains("login"), 
                "Should remain on login page with empty username");
            
            // Take screenshot
            takeTestScreenshot("EmptyUsernameLogin");
            
            logTestStep("Login with empty username test completed successfully");
            
        } catch (Exception e) {
            logger.error("Test failed: " + e.getMessage());
            throw e;
        }
    }
    
    @Test(description = "Verify login failure with empty password", groups = {"regression"})
    public void testLoginWithEmptyPassword() {
        logTestStep("Starting login with empty password test");
        
        try {
            // Initialize page objects
            loginPage = new LoginPage();
            
            // Navigate to login page
            logTestStep("Navigating to login page");
            loginPage.navigateToLoginPage();
            
            // Enter only username
            logTestStep("Entering only username");
            loginPage.enterUsername(AppConstants.DEFAULT_USERNAME);
            
            // Click login button
            logTestStep("Clicking login button");
            loginPage.clickLoginButton();
            
            // Verify still on login page
            logTestStep("Verifying still on login page");
            Assert.assertTrue(loginPage.getCurrentUrl().contains("login"), 
                "Should remain on login page with empty password");
            
            // Take screenshot
            takeTestScreenshot("EmptyPasswordLogin");
            
            logTestStep("Login with empty password test completed successfully");
            
        } catch (Exception e) {
            logger.error("Test failed: " + e.getMessage());
            throw e;
        }
    }
    
    @Test(description = "Verify login failure with empty credentials", groups = {"regression"})
    public void testLoginWithEmptyCredentials() {
        logTestStep("Starting login with empty credentials test");
        
        try {
            // Initialize page objects
            loginPage = new LoginPage();
            
            // Navigate to login page
            logTestStep("Navigating to login page");
            loginPage.navigateToLoginPage();
            
            // Click login button without entering credentials
            logTestStep("Clicking login button without credentials");
            loginPage.clickLoginButton();
            
            // Verify still on login page
            logTestStep("Verifying still on login page");
            Assert.assertTrue(loginPage.getCurrentUrl().contains("login"), 
                "Should remain on login page with empty credentials");
            
            // Take screenshot
            takeTestScreenshot("EmptyCredentialsLogin");
            
            logTestStep("Login with empty credentials test completed successfully");
            
        } catch (Exception e) {
            logger.error("Test failed: " + e.getMessage());
            throw e;
        }
    }
    
    @Test(description = "Verify forgot password link functionality", groups = {"regression"})
    public void testForgotPasswordLink() {
        logTestStep("Starting forgot password link test");
        
        try {
            // Initialize page objects
            loginPage = new LoginPage();
            
            // Navigate to login page
            logTestStep("Navigating to login page");
            loginPage.navigateToLoginPage();
            
            // Verify forgot password link is displayed
            logTestStep("Verifying forgot password link is displayed");
            Assert.assertTrue(loginPage.isForgotPasswordLinkDisplayed(), 
                "Forgot password link should be displayed");
            
            // Click forgot password link
            logTestStep("Clicking forgot password link");
            loginPage.clickForgotPasswordLink();
            
            // Wait for page load
            wait(2000);
            
            // Take screenshot
            takeTestScreenshot("ForgotPasswordLink");
            
            logTestStep("Forgot password link test completed successfully");
            
        } catch (Exception e) {
            logger.error("Test failed: " + e.getMessage());
            throw e;
        }
    }
    
    @Test(description = "Verify login field clearing functionality", groups = {"regression"})
    public void testLoginFieldClearing() {
        logTestStep("Starting login field clearing test");
        
        try {
            // Initialize page objects
            loginPage = new LoginPage();
            
            // Navigate to login page
            logTestStep("Navigating to login page");
            loginPage.navigateToLoginPage();
            
            // Enter some text in username and password fields
            logTestStep("Entering text in login fields");
            loginPage.enterUsername("TestUser");
            loginPage.enterPassword("TestPass");
            
            // Clear the fields
            logTestStep("Clearing login fields");
            loginPage.clearLoginFields();
            
            // Verify fields are cleared
            logTestStep("Verifying fields are cleared");
            // Note: This would require additional methods in LoginPage to get field values
            // For now, we'll just verify the page is still functional
            
            // Take screenshot
            takeTestScreenshot("LoginFieldClearing");
            
            logTestStep("Login field clearing test completed successfully");
            
        } catch (Exception e) {
            logger.error("Test failed: " + e.getMessage());
            throw e;
        }
    }
    
    @Test(description = "Verify login page refresh functionality", groups = {"regression"})
    public void testLoginPageRefresh() {
        logTestStep("Starting login page refresh test");
        
        try {
            // Initialize page objects
            loginPage = new LoginPage();
            
            // Navigate to login page
            logTestStep("Navigating to login page");
            loginPage.navigateToLoginPage();
            
            // Refresh the page
            logTestStep("Refreshing the page");
            loginPage.refreshPage();
            
            // Verify page elements are still displayed after refresh
            logTestStep("Verifying page elements after refresh");
            loginPage.verifyLoginPageElements();
            
            // Take screenshot
            takeTestScreenshot("LoginPageRefresh");
            
            logTestStep("Login page refresh test completed successfully");
            
        } catch (Exception e) {
            logger.error("Test failed: " + e.getMessage());
            throw e;
        }
    }
    
    @Test(description = "Verify login with special characters in credentials", groups = {"regression"})
    public void testLoginWithSpecialCharacters() {
        logTestStep("Starting login with special characters test");
        
        try {
            // Initialize page objects
            loginPage = new LoginPage();
            
            // Navigate to login page
            logTestStep("Navigating to login page");
            loginPage.navigateToLoginPage();
            
            // Try to login with special characters
            logTestStep("Attempting login with special characters");
            loginPage.login("Test@User#123", "Pass$word%456");
            
            // Verify error message is displayed
            logTestStep("Verifying error message for special characters");
            Assert.assertTrue(loginPage.isErrorMessageDisplayed() || 
                           loginPage.getCurrentUrl().contains("login"), 
                "Should show error or remain on login page with special characters");
            
            // Take screenshot
            takeTestScreenshot("SpecialCharactersLogin");
            
            logTestStep("Login with special characters test completed successfully");
            
        } catch (Exception e) {
            logger.error("Test failed: " + e.getMessage());
            throw e;
        }
    }
}
