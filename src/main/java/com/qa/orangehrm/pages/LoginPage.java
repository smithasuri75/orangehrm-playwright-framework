package com.qa.orangehrm.pages;

import com.qa.orangehrm.constants.AppConstants;


/**
 * Login page object for OrangeHRM
 */
public class LoginPage extends BasePage {
    
    // Page elements
    private static final String USERNAME_FIELD = "input[name='username']";
    private static final String PASSWORD_FIELD = "input[name='password']";
    private static final String LOGIN_BUTTON = "button[type='submit']";
    private static final String LOGIN_PANEL_HEADER = ".orangehrm-login-slot h5";
    private static final String LOGIN_ERROR_MESSAGE = ".oxd-alert-content-text";
    private static final String FORGOT_PASSWORD_LINK = ".oxd-text--p";
    private static final String ORANGEHRM_LOGO = ".orangehrm-login-branding img";
    private static final String LOGIN_FORM = ".orangehrm-login-form";
    
    /**
     * Navigate to login page
     */
    public void navigateToLoginPage() {
        navigateTo(AppConstants.LOGIN_URL);
        waitForPageLoad();
        logger.info("Navigated to login page");
    }
    
    /**
     * Enter username
     */
    public void enterUsername(String username) {
        type(USERNAME_FIELD, username);
        logger.info("Entered username: " + username);
    }
    
    /**
     * Enter password
     */
    public void enterPassword(String password) {
        type(PASSWORD_FIELD, password);
        logger.info("Entered password: " + password);
    }
    
    /**
     * Click login button
     */
    public void clickLoginButton() {
        click(LOGIN_BUTTON);
        logger.info("Clicked login button");
    }
    
    /**
     * Perform login with given credentials
     */
    public void login(String username, String password) {
        enterUsername(username);
        enterPassword(password);
        clickLoginButton();
        waitForPageLoad();
        logger.info("Performed login with username: " + username);
    }
    
    /**
     * Perform login with default credentials
     */
    public void loginWithDefaultCredentials() {
        login(AppConstants.DEFAULT_USERNAME, AppConstants.DEFAULT_PASSWORD);
    }
    
    /**
     * Check if login panel header is displayed
     */
    public boolean isLoginPanelHeaderDisplayed() {
        return isElementVisible(LOGIN_PANEL_HEADER);
    }
    
    /**
     * Get login panel header text
     */
    public String getLoginPanelHeaderText() {
        return getText(LOGIN_PANEL_HEADER);
    }
    
    /**
     * Check if username field is displayed
     */
    public boolean isUsernameFieldDisplayed() {
        return isElementVisible(USERNAME_FIELD);
    }
    
    /**
     * Check if password field is displayed
     */
    public boolean isPasswordFieldDisplayed() {
        return isElementVisible(PASSWORD_FIELD);
    }
    
    /**
     * Check if login button is displayed
     */
    public boolean isLoginButtonDisplayed() {
        return isElementVisible(LOGIN_BUTTON);
    }
    
    /**
     * Check if OrangeHRM logo is displayed
     */
    public boolean isLogoDisplayed() {
        return isElementVisible(ORANGEHRM_LOGO);
    }
    
    /**
     * Check if login form is displayed
     */
    public boolean isLoginFormDisplayed() {
        return isElementVisible(LOGIN_FORM);
    }
    
    /**
     * Check if error message is displayed
     */
    public boolean isErrorMessageDisplayed() {
        return isElementVisible(LOGIN_ERROR_MESSAGE);
    }
    
    /**
     * Get error message text
     */
    public String getErrorMessageText() {
        if (isErrorMessageDisplayed()) {
            return getText(LOGIN_ERROR_MESSAGE);
        }
        return "";
    }
    
    /**
     * Check if forgot password link is displayed
     */
    public boolean isForgotPasswordLinkDisplayed() {
        return isElementVisible(FORGOT_PASSWORD_LINK);
    }
    
    /**
     * Click forgot password link
     */
    public void clickForgotPasswordLink() {
        click(FORGOT_PASSWORD_LINK);
        logger.info("Clicked forgot password link");
    }
    
    /**
     * Clear username field
     */
    public void clearUsernameField() {
        clearAndType(USERNAME_FIELD, "");
        logger.info("Cleared username field");
    }
    
    /**
     * Clear password field
     */
    public void clearPasswordField() {
        clearAndType(PASSWORD_FIELD, "");
        logger.info("Cleared password field");
    }
    
    /**
     * Clear both username and password fields
     */
    public void clearLoginFields() {
        clearUsernameField();
        clearPasswordField();
        logger.info("Cleared both login fields");
    }
    
    /**
     * Verify login page elements are displayed
     */
    public boolean verifyLoginPageElements() {
        boolean headerDisplayed = isLoginPanelHeaderDisplayed();
        boolean usernameDisplayed = isUsernameFieldDisplayed();
        boolean passwordDisplayed = isPasswordFieldDisplayed();
        boolean loginButtonDisplayed = isLoginButtonDisplayed();
        boolean logoDisplayed = isLogoDisplayed();
        boolean loginFormDisplayed = isLoginFormDisplayed();
        
        boolean allElementsDisplayed = headerDisplayed && usernameDisplayed && 
                                     passwordDisplayed && loginButtonDisplayed && 
                                     logoDisplayed && loginFormDisplayed;
        
        if (allElementsDisplayed) {
            logger.info("All login page elements are displayed correctly");
        } else {
            logger.warn("Some login page elements are not displayed");
        }
        
        return allElementsDisplayed;
    }
    
    /**
     * Verify login panel header text
     */
    public boolean verifyLoginPanelHeaderText() {
        String actualHeader = getLoginPanelHeaderText();
        boolean headerMatches = AppConstants.LOGIN_PANEL_HEADER.equals(actualHeader);
        
        if (headerMatches) {
            logger.info("Login panel header text verified: " + actualHeader);
        } else {
            logger.warn("Login panel header text mismatch. Expected: " + AppConstants.LOGIN_PANEL_HEADER + ", Actual: " + actualHeader);
        }
        
        return headerMatches;
    }
    
    /**
     * Verify page title
     */
    public boolean verifyPageTitle() {
        String actualTitle = getPageTitle();
        boolean titleContainsExpected = actualTitle.contains(AppConstants.LOGIN_PAGE_TITLE);
        
        if (titleContainsExpected) {
            logger.info("Page title verified: " + actualTitle);
        } else {
            logger.warn("Page title mismatch. Expected to contain: " + AppConstants.LOGIN_PAGE_TITLE + ", Actual: " + actualTitle);
        }
        
        return titleContainsExpected;
    }
    
    /**
     * Verify current URL
     */
    public boolean verifyCurrentUrl() {
        String actualUrl = getCurrentUrl();
        boolean urlContainsExpected = actualUrl.contains(AppConstants.LOGIN_URL);
        
        if (urlContainsExpected) {
            logger.info("Current URL verified: " + actualUrl);
        } else {
            logger.warn("Current URL mismatch. Expected to contain: " + AppConstants.LOGIN_URL + ", Actual: " + actualUrl);
        }
        
        return urlContainsExpected;
    }
    
    /**
     * Verify error message for invalid credentials
     */
    public boolean verifyErrorMessageForInvalidCredentials() {
        boolean errorDisplayed = isErrorMessageDisplayed();
        String errorMessage = getErrorMessageText();
        boolean errorContainsExpected = errorMessage.contains(AppConstants.LOGIN_ERROR_MESSAGE) || 
                                     errorMessage.contains("Invalid") || 
                                     errorMessage.contains("Invalid credentials");
        
        boolean verificationPassed = errorDisplayed && errorContainsExpected;
        
        if (verificationPassed) {
            logger.info("Error message verified: " + errorMessage);
        } else {
            logger.warn("Error message verification failed. Displayed: " + errorDisplayed + ", Contains expected: " + errorContainsExpected);
        }
        
        return verificationPassed;
    }
    
    /**
     * Take screenshot of login page
     */
    public String takeLoginPageScreenshot(String testName) {
        return takeScreenshot("LoginPage_" + testName);
    }
}
