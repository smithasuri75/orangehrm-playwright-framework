package com.qa.orangehrm.pages;

import com.qa.orangehrm.constants.AppConstants;


/**
 * Dashboard page object for OrangeHRM
 */
public class DashboardPage extends BasePage {
    
    // Page elements
    private static final String DASHBOARD_HEADER = ".oxd-topbar-header-breadcrumb h6";
    private static final String WELCOME_MESSAGE = ".oxd-userdropdown-name";
    private static final String USER_DROPDOWN = ".oxd-userdropdown-tab";
    private static final String LOGOUT_LINK = "text=Logout";
    private static final String DASHBOARD_CARDS = ".oxd-grid-3 .oxd-grid-item";
    private static final String QUICK_LAUNCH_SECTION = ".quickLaunch";
    private static final String LEGEND_SECTION = ".legend";
    private static final String EMPLOYEE_DISTRIBUTION_CHART = ".oxd-chart";
    private static final String SIDE_MENU = ".oxd-main-menu";
    private static final String ADMIN_MENU = "text=Admin";
    private static final String PIM_MENU = "text=PIM";
    private static final String LEAVE_MENU = "text=Leave";
    private static final String TIME_MENU = "text=Time";
    private static final String RECRUITMENT_MENU = "text=Recruitment";
    private static final String MY_INFO_MENU = "text=My Info";
    private static final String PERFORMANCE_MENU = "text=Performance";
    private static final String DASHBOARD_MENU = "text=Dashboard";
    private static final String DIRECTORY_MENU = "text=Directory";
    private static final String MAINTENANCE_MENU = "text=Maintenance";
    private static final String BUZZ_MENU = "text=Buzz";
    
    /**
     * Check if dashboard header is displayed
     */
    public boolean isDashboardHeaderDisplayed() {
        return isElementVisible(DASHBOARD_HEADER);
    }
    
    /**
     * Get dashboard header text
     */
    public String getDashboardHeaderText() {
        return getText(DASHBOARD_HEADER);
    }
    
    /**
     * Check if welcome message is displayed
     */
    public boolean isWelcomeMessageDisplayed() {
        return isElementVisible(WELCOME_MESSAGE);
    }
    
    /**
     * Get welcome message text
     */
    public String getWelcomeMessageText() {
        return getText(WELCOME_MESSAGE);
    }
    
    /**
     * Check if user dropdown is displayed
     */
    public boolean isUserDropdownDisplayed() {
        return isElementVisible(USER_DROPDOWN);
    }
    
    /**
     * Click user dropdown
     */
    public void clickUserDropdown() {
        click(USER_DROPDOWN);
        logger.info("Clicked user dropdown");
    }
    
    /**
     * Click logout link
     */
    public void clickLogout() {
        clickUserDropdown();
        wait(1000); // Wait for dropdown to open
        click(LOGOUT_LINK);
        waitForPageLoad();
        logger.info("Clicked logout link");
    }
    
    /**
     * Check if dashboard cards are displayed
     */
    public boolean areDashboardCardsDisplayed() {
        return isElementVisible(DASHBOARD_CARDS);
    }
    
    /**
     * Check if quick launch section is displayed
     */
    public boolean isQuickLaunchSectionDisplayed() {
        return isElementVisible(QUICK_LAUNCH_SECTION);
    }
    
    /**
     * Check if legend section is displayed
     */
    public boolean isLegendSectionDisplayed() {
        return isElementVisible(LEGEND_SECTION);
    }
    
    /**
     * Check if employee distribution chart is displayed
     */
    public boolean isEmployeeDistributionChartDisplayed() {
        return isElementVisible(EMPLOYEE_DISTRIBUTION_CHART);
    }
    
    /**
     * Check if side menu is displayed
     */
    public boolean isSideMenuDisplayed() {
        return isElementVisible(SIDE_MENU);
    }
    
    /**
     * Click Admin menu
     */
    public void clickAdminMenu() {
        click(ADMIN_MENU);
        waitForPageLoad();
        logger.info("Clicked Admin menu");
    }
    
    /**
     * Click PIM menu
     */
    public void clickPIMMenu() {
        click(PIM_MENU);
        waitForPageLoad();
        logger.info("Clicked PIM menu");
    }
    
    /**
     * Click Leave menu
     */
    public void clickLeaveMenu() {
        click(LEAVE_MENU);
        waitForPageLoad();
        logger.info("Clicked Leave menu");
    }
    
    /**
     * Click Time menu
     */
    public void clickTimeMenu() {
        click(TIME_MENU);
        waitForPageLoad();
        logger.info("Clicked Time menu");
    }
    
    /**
     * Click Recruitment menu
     */
    public void clickRecruitmentMenu() {
        click(RECRUITMENT_MENU);
        waitForPageLoad();
        logger.info("Clicked Recruitment menu");
    }
    
    /**
     * Click My Info menu
     */
    public void clickMyInfoMenu() {
        click(MY_INFO_MENU);
        waitForPageLoad();
        logger.info("Clicked My Info menu");
    }
    
    /**
     * Click Performance menu
     */
    public void clickPerformanceMenu() {
        click(PERFORMANCE_MENU);
        waitForPageLoad();
        logger.info("Clicked Performance menu");
    }
    
    /**
     * Click Dashboard menu
     */
    public void clickDashboardMenu() {
        click(DASHBOARD_MENU);
        waitForPageLoad();
        logger.info("Clicked Dashboard menu");
    }
    
    /**
     * Click Directory menu
     */
    public void clickDirectoryMenu() {
        click(DIRECTORY_MENU);
        waitForPageLoad();
        logger.info("Clicked Directory menu");
    }
    
    /**
     * Click Maintenance menu
     */
    public void clickMaintenanceMenu() {
        click(MAINTENANCE_MENU);
        waitForPageLoad();
        logger.info("Clicked Maintenance menu");
    }
    
    /**
     * Click Buzz menu
     */
    public void clickBuzzMenu() {
        click(BUZZ_MENU);
        waitForPageLoad();
        logger.info("Clicked Buzz menu");
    }
    
    /**
     * Navigate to Dashboard section
     */
    public void navigateToDashboard() {
        clickDashboardMenu();
        logger.info("Navigated to Dashboard section");
    }
    
    /**
     * Verify dashboard page elements are displayed
     */
    public boolean verifyDashboardPageElements() {
        boolean headerDisplayed = isDashboardHeaderDisplayed();
        boolean welcomeDisplayed = isWelcomeMessageDisplayed();
        boolean userDropdownDisplayed = isUserDropdownDisplayed();
        boolean cardsDisplayed = areDashboardCardsDisplayed();
        boolean quickLaunchDisplayed = isQuickLaunchSectionDisplayed();
        boolean legendDisplayed = isLegendSectionDisplayed();
        boolean chartDisplayed = isEmployeeDistributionChartDisplayed();
        boolean sideMenuDisplayed = isSideMenuDisplayed();
        
        boolean allElementsDisplayed = headerDisplayed && welcomeDisplayed && 
                                     userDropdownDisplayed && cardsDisplayed && 
                                     quickLaunchDisplayed && legendDisplayed && 
                                     chartDisplayed && sideMenuDisplayed;
        
        if (allElementsDisplayed) {
            logger.info("All dashboard page elements are displayed correctly");
        } else {
            logger.warn("Some dashboard page elements are not displayed");
        }
        
        return allElementsDisplayed;
    }
    
    /**
     * Verify dashboard header text
     */
    public boolean verifyDashboardHeaderText() {
        String actualHeader = getDashboardHeaderText();
        boolean headerContainsExpected = actualHeader.contains("Dashboard") || actualHeader.contains("PIM");
        
        if (headerContainsExpected) {
            logger.info("Dashboard header text verified: " + actualHeader);
        } else {
            logger.warn("Dashboard header text mismatch. Expected to contain 'Dashboard' or 'PIM', Actual: " + actualHeader);
        }
        
        return headerContainsExpected;
    }
    
    /**
     * Verify welcome message
     */
    public boolean verifyWelcomeMessage() {
        String actualWelcome = getWelcomeMessageText();
        boolean welcomeContainsExpected = actualWelcome.contains(AppConstants.DASHBOARD_WELCOME_MESSAGE) || 
                                        actualWelcome.contains("Admin");
        
        if (welcomeContainsExpected) {
            logger.info("Welcome message verified: " + actualWelcome);
        } else {
            logger.warn("Welcome message mismatch. Expected to contain '" + AppConstants.DASHBOARD_WELCOME_MESSAGE + "' or 'Admin', Actual: " + actualWelcome);
        }
        
        return welcomeContainsExpected;
    }
    
    /**
     * Verify page title
     */
    public boolean verifyPageTitle() {
        String actualTitle = getPageTitle();
        boolean titleContainsExpected = actualTitle.contains(AppConstants.DASHBOARD_PAGE_TITLE);
        
        if (titleContainsExpected) {
            logger.info("Page title verified: " + actualTitle);
        } else {
            logger.warn("Page title mismatch. Expected to contain: " + AppConstants.DASHBOARD_PAGE_TITLE + ", Actual: " + actualTitle);
        }
        
        return titleContainsExpected;
    }
    
    /**
     * Verify current URL
     */
    public boolean verifyCurrentUrl() {
        String actualUrl = getCurrentUrl();
        boolean urlContainsExpected = actualUrl.contains(AppConstants.DASHBOARD_URL) || 
                                    actualUrl.contains("dashboard") || 
                                    actualUrl.contains("pim");
        
        if (urlContainsExpected) {
            logger.info("Current URL verified: " + actualUrl);
        } else {
            logger.warn("Current URL mismatch. Expected to contain dashboard-related URL, Actual: " + actualUrl);
        }
        
        return urlContainsExpected;
    }
    
    /**
     * Verify successful login by checking dashboard elements
     */
    public boolean verifySuccessfulLogin() {
        boolean elementsVerified = verifyDashboardPageElements();
        boolean headerVerified = verifyDashboardHeaderText();
        boolean welcomeVerified = verifyWelcomeMessage();
        boolean titleVerified = verifyPageTitle();
        boolean urlVerified = verifyCurrentUrl();
        
        boolean allVerified = elementsVerified && headerVerified && 
                             welcomeVerified && titleVerified && urlVerified;
        
        if (allVerified) {
            logger.info("Successful login verified - all dashboard elements are present");
        } else {
            logger.warn("Login verification failed - some dashboard elements are missing");
        }
        
        return allVerified;
    }
    
    /**
     * Navigate to Admin section
     */
    public void navigateToAdmin() {
        clickAdminMenu();
        logger.info("Navigated to Admin section");
    }
    
    /**
     * Navigate to PIM section
     */
    public void navigateToPIM() {
        clickPIMMenu();
        logger.info("Navigated to PIM section");
    }
    
    /**
     * Navigate to Leave section
     */
    public void navigateToLeave() {
        clickLeaveMenu();
        logger.info("Navigated to Leave section");
    }
    
    /**
     * Navigate to Time section
     */
    public void navigateToTime() {
        clickTimeMenu();
        logger.info("Navigated to Time section");
    }
    
    /**
     * Navigate to Recruitment section
     */
    public void navigateToRecruitment() {
        clickRecruitmentMenu();
        logger.info("Navigated to Recruitment section");
    }
    
    /**
     * Navigate to My Info section
     */
    public void navigateToMyInfo() {
        clickMyInfoMenu();
        logger.info("Navigated to My Info section");
    }
    
    /**
     * Navigate to Performance section
     */
    public void navigateToPerformance() {
        clickPerformanceMenu();
        logger.info("Navigated to Performance section");
    }
    
    /**
     * Navigate to Directory section
     */
    public void navigateToDirectory() {
        clickDirectoryMenu();
        logger.info("Navigated to Directory section");
    }
    
    /**
     * Navigate to Maintenance section
     */
    public void navigateToMaintenance() {
        clickMaintenanceMenu();
        logger.info("Navigated to Maintenance section");
    }
    
    /**
     * Navigate to Buzz section
     */
    public void navigateToBuzz() {
        clickBuzzMenu();
        logger.info("Navigated to Buzz section");
    }
    
    /**
     * Take screenshot of dashboard page
     */
    public String takeDashboardPageScreenshot(String testName) {
        return takeScreenshot("DashboardPage_" + testName);
    }
}
