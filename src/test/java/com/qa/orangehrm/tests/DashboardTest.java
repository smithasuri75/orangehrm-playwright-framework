package com.qa.orangehrm.tests;

import com.qa.orangehrm.base.BaseTest;
import com.qa.orangehrm.pages.DashboardPage;
import com.qa.orangehrm.pages.LoginPage;
import org.testng.Assert;
import org.testng.annotations.Test;

/**
 * Dashboard functionality tests for OrangeHRM
 */
public class DashboardTest extends BaseTest {
    
    private LoginPage loginPage;
    private DashboardPage dashboardPage;
    
    @Test(description = "Verify dashboard elements after successful login", groups = {"smoke", "regression"})
    public void testDashboardElementsAfterLogin() {
        logTestStep("Starting dashboard elements verification test");
        
        try {
            // Initialize page objects
            loginPage = new LoginPage();
            dashboardPage = new DashboardPage();
            
            // Navigate to login page and login
            logTestStep("Navigating to login page and performing login");
            loginPage.navigateToLoginPage();
            loginPage.loginWithDefaultCredentials();
            
            // Verify dashboard elements
            logTestStep("Verifying dashboard page elements");
            Assert.assertTrue(dashboardPage.verifyDashboardPageElements(), "All dashboard page elements should be displayed");
            
            // Verify dashboard header text
            logTestStep("Verifying dashboard header text");
            Assert.assertTrue(dashboardPage.verifyDashboardHeaderText(), "Dashboard header text should contain expected value");
            
            // Verify welcome message
            logTestStep("Verifying welcome message");
            Assert.assertTrue(dashboardPage.verifyWelcomeMessage(), "Welcome message should contain expected text");
            
            // Verify page title
            logTestStep("Verifying page title");
            Assert.assertTrue(dashboardPage.verifyPageTitle(), "Page title should contain expected value");
            
            // Verify current URL
            logTestStep("Verifying current URL");
            Assert.assertTrue(dashboardPage.verifyCurrentUrl(), "Current URL should contain expected dashboard URL");
            
            // Take screenshot
            takeTestScreenshot("DashboardElementsAfterLogin");
            
            logTestStep("Dashboard elements verification test completed successfully");
            
        } catch (Exception e) {
            logger.error("Test failed: " + e.getMessage());
            throw e;
        }
    }
    
    @Test(description = "Verify navigation to Admin section", groups = {"regression"})
    public void testNavigateToAdminSection() {
        logTestStep("Starting Admin section navigation test");
        
        try {
            // Initialize page objects and login
            loginPage = new LoginPage();
            dashboardPage = new DashboardPage();
            
            logTestStep("Performing login to access dashboard");
            loginPage.navigateToLoginPage();
            loginPage.loginWithDefaultCredentials();
            
            // Navigate to Admin section
            logTestStep("Navigating to Admin section");
            dashboardPage.navigateToAdmin();
            
            // Wait for page load
            wait(2000);
            
            // Verify navigation (check URL or page elements)
            logTestStep("Verifying navigation to Admin section");
            String currentUrl = dashboardPage.getCurrentUrl();
            Assert.assertTrue(currentUrl.contains("admin") || currentUrl.contains("system"), 
                "Should be navigated to Admin section");
            
            // Take screenshot
            takeTestScreenshot("AdminSectionNavigation");
            
            logTestStep("Admin section navigation test completed successfully");
            
        } catch (Exception e) {
            logger.error("Test failed: " + e.getMessage());
            throw e;
        }
    }
    
    @Test(description = "Verify navigation to PIM section", groups = {"regression"})
    public void testNavigateToPIMSection() {
        logTestStep("Starting PIM section navigation test");
        
        try {
            // Initialize page objects and login
            loginPage = new LoginPage();
            dashboardPage = new DashboardPage();
            
            logTestStep("Performing login to access dashboard");
            loginPage.navigateToLoginPage();
            loginPage.loginWithDefaultCredentials();
            
            // Navigate to PIM section
            logTestStep("Navigating to PIM section");
            dashboardPage.navigateToPIM();
            
            // Wait for page load
            wait(2000);
            
            // Verify navigation
            logTestStep("Verifying navigation to PIM section");
            String currentUrl = dashboardPage.getCurrentUrl();
            Assert.assertTrue(currentUrl.contains("pim"), 
                "Should be navigated to PIM section");
            
            // Take screenshot
            takeTestScreenshot("PIMSectionNavigation");
            
            logTestStep("PIM section navigation test completed successfully");
            
        } catch (Exception e) {
            logger.error("Test failed: " + e.getMessage());
            throw e;
        }
    }
    
    @Test(description = "Verify navigation to Leave section", groups = {"regression"})
    public void testNavigateToLeaveSection() {
        logTestStep("Starting Leave section navigation test");
        
        try {
            // Initialize page objects and login
            loginPage = new LoginPage();
            dashboardPage = new DashboardPage();
            
            logTestStep("Performing login to access dashboard");
            loginPage.navigateToLoginPage();
            loginPage.loginWithDefaultCredentials();
            
            // Navigate to Leave section
            logTestStep("Navigating to Leave section");
            dashboardPage.navigateToLeave();
            
            // Wait for page load
            wait(2000);
            
            // Verify navigation
            logTestStep("Verifying navigation to Leave section");
            String currentUrl = dashboardPage.getCurrentUrl();
            Assert.assertTrue(currentUrl.contains("leave"), 
                "Should be navigated to Leave section");
            
            // Take screenshot
            takeTestScreenshot("LeaveSectionNavigation");
            
            logTestStep("Leave section navigation test completed successfully");
            
        } catch (Exception e) {
            logger.error("Test failed: " + e.getMessage());
            throw e;
        }
    }
    
    @Test(description = "Verify navigation to Time section", groups = {"regression"})
    public void testNavigateToTimeSection() {
        logTestStep("Starting Time section navigation test");
        
        try {
            // Initialize page objects and login
            loginPage = new LoginPage();
            dashboardPage = new DashboardPage();
            
            logTestStep("Performing login to access dashboard");
            loginPage.navigateToLoginPage();
            loginPage.loginWithDefaultCredentials();
            
            // Navigate to Time section
            logTestStep("Navigating to Time section");
            dashboardPage.navigateToTime();
            
            // Wait for page load
            wait(2000);
            
            // Verify navigation
            logTestStep("Verifying navigation to Time section");
            String currentUrl = dashboardPage.getCurrentUrl();
            Assert.assertTrue(currentUrl.contains("time"), 
                "Should be navigated to Time section");
            
            // Take screenshot
            takeTestScreenshot("TimeSectionNavigation");
            
            logTestStep("Time section navigation test completed successfully");
            
        } catch (Exception e) {
            logger.error("Test failed: " + e.getMessage());
            throw e;
        }
    }
    
    @Test(description = "Verify navigation to Recruitment section", groups = {"regression"})
    public void testNavigateToRecruitmentSection() {
        logTestStep("Starting Recruitment section navigation test");
        
        try {
            // Initialize page objects and login
            loginPage = new LoginPage();
            dashboardPage = new DashboardPage();
            
            logTestStep("Performing login to access dashboard");
            loginPage.navigateToLoginPage();
            loginPage.loginWithDefaultCredentials();
            
            // Navigate to Recruitment section
            logTestStep("Navigating to Recruitment section");
            dashboardPage.navigateToRecruitment();
            
            // Wait for page load
            wait(2000);
            
            // Verify navigation
            logTestStep("Verifying navigation to Recruitment section");
            String currentUrl = dashboardPage.getCurrentUrl();
            Assert.assertTrue(currentUrl.contains("recruitment"), 
                "Should be navigated to Recruitment section");
            
            // Take screenshot
            takeTestScreenshot("RecruitmentSectionNavigation");
            
            logTestStep("Recruitment section navigation test completed successfully");
            
        } catch (Exception e) {
            logger.error("Test failed: " + e.getMessage());
            throw e;
        }
    }
    
    @Test(description = "Verify navigation to My Info section", groups = {"regression"})
    public void testNavigateToMyInfoSection() {
        logTestStep("Starting My Info section navigation test");
        
        try {
            // Initialize page objects and login
            loginPage = new LoginPage();
            dashboardPage = new DashboardPage();
            
            logTestStep("Performing login to access dashboard");
            loginPage.navigateToLoginPage();
            loginPage.loginWithDefaultCredentials();
            
            // Navigate to My Info section
            logTestStep("Navigating to My Info section");
            dashboardPage.navigateToMyInfo();
            
            // Wait for page load
            wait(2000);
            
            // Verify navigation
            logTestStep("Verifying navigation to My Info section");
            String currentUrl = dashboardPage.getCurrentUrl();
            Assert.assertTrue(currentUrl.contains("pim/viewMyDetails"), 
                "Should be navigated to My Info section");
            
            // Take screenshot
            takeTestScreenshot("MyInfoSectionNavigation");
            
            logTestStep("My Info section navigation test completed successfully");
            
        } catch (Exception e) {
            logger.error("Test failed: " + e.getMessage());
            throw e;
        }
    }
    
    @Test(description = "Verify navigation to Performance section", groups = {"regression"})
    public void testNavigateToPerformanceSection() {
        logTestStep("Starting Performance section navigation test");
        
        try {
            // Initialize page objects and login
            loginPage = new LoginPage();
            dashboardPage = new DashboardPage();
            
            logTestStep("Performing login to access dashboard");
            loginPage.navigateToLoginPage();
            loginPage.loginWithDefaultCredentials();
            
            // Navigate to Performance section
            logTestStep("Navigating to Performance section");
            dashboardPage.navigateToPerformance();
            
            // Wait for page load
            wait(2000);
            
            // Verify navigation
            logTestStep("Verifying navigation to Performance section");
            String currentUrl = dashboardPage.getCurrentUrl();
            Assert.assertTrue(currentUrl.contains("performance"), 
                "Should be navigated to Performance section");
            
            // Take screenshot
            takeTestScreenshot("PerformanceSectionNavigation");
            
            logTestStep("Performance section navigation test completed successfully");
            
        } catch (Exception e) {
            logger.error("Test failed: " + e.getMessage());
            throw e;
        }
    }
    
    @Test(description = "Verify navigation to Directory section", groups = {"regression"})
    public void testNavigateToDirectorySection() {
        logTestStep("Starting Directory section navigation test");
        
        try {
            // Initialize page objects and login
            loginPage = new LoginPage();
            dashboardPage = new DashboardPage();
            
            logTestStep("Performing login to access dashboard");
            loginPage.navigateToLoginPage();
            loginPage.loginWithDefaultCredentials();
            
            // Navigate to Directory section
            logTestStep("Navigating to Directory section");
            dashboardPage.navigateToDirectory();
            
            // Wait for page load
            wait(2000);
            
            // Verify navigation
            logTestStep("Verifying navigation to Directory section");
            String currentUrl = dashboardPage.getCurrentUrl();
            Assert.assertTrue(currentUrl.contains("directory"), 
                "Should be navigated to Directory section");
            
            // Take screenshot
            takeTestScreenshot("DirectorySectionNavigation");
            
            logTestStep("Directory section navigation test completed successfully");
            
        } catch (Exception e) {
            logger.error("Test failed: " + e.getMessage());
            throw e;
        }
    }
    
    @Test(description = "Verify navigation to Maintenance section", groups = {"regression"})
    public void testNavigateToMaintenanceSection() {
        logTestStep("Starting Maintenance section navigation test");
        
        try {
            // Initialize page objects and login
            loginPage = new LoginPage();
            dashboardPage = new DashboardPage();
            
            logTestStep("Performing login to access dashboard");
            loginPage.navigateToLoginPage();
            loginPage.loginWithDefaultCredentials();
            
            // Navigate to Maintenance section
            logTestStep("Navigating to Maintenance section");
            dashboardPage.navigateToMaintenance();
            
            // Wait for page load
            wait(2000);
            
            // Verify navigation
            logTestStep("Verifying navigation to Maintenance section");
            String currentUrl = dashboardPage.getCurrentUrl();
            Assert.assertTrue(currentUrl.contains("maintenance"), 
                "Should be navigated to Maintenance section");
            
            // Take screenshot
            takeTestScreenshot("MaintenanceSectionNavigation");
            
            logTestStep("Maintenance section navigation test completed successfully");
            
        } catch (Exception e) {
            logger.error("Test failed: " + e.getMessage());
            throw e;
        }
    }
    
    @Test(description = "Verify navigation to Buzz section", groups = {"regression"})
    public void testNavigateToBuzzSection() {
        logTestStep("Starting Buzz section navigation test");
        
        try {
            // Initialize page objects and login
            loginPage = new LoginPage();
            dashboardPage = new DashboardPage();
            
            logTestStep("Performing login to access dashboard");
            loginPage.navigateToLoginPage();
            loginPage.loginWithDefaultCredentials();
            
            // Navigate to Buzz section
            logTestStep("Navigating to Buzz section");
            dashboardPage.navigateToBuzz();
            
            // Wait for page load
            wait(2000);
            
            // Verify navigation
            logTestStep("Verifying navigation to Buzz section");
            String currentUrl = dashboardPage.getCurrentUrl();
            Assert.assertTrue(currentUrl.contains("buzz"), 
                "Should be navigated to Buzz section");
            
            // Take screenshot
            takeTestScreenshot("BuzzSectionNavigation");
            
            logTestStep("Buzz section navigation test completed successfully");
            
        } catch (Exception e) {
            logger.error("Test failed: " + e.getMessage());
            throw e;
        }
    }
    
    @Test(description = "Verify logout functionality", groups = {"smoke", "regression"})
    public void testLogoutFunctionality() {
        logTestStep("Starting logout functionality test");
        
        try {
            // Initialize page objects and login
            loginPage = new LoginPage();
            dashboardPage = new DashboardPage();
            
            logTestStep("Performing login to access dashboard");
            loginPage.navigateToLoginPage();
            loginPage.loginWithDefaultCredentials();
            
            // Verify dashboard is displayed
            logTestStep("Verifying dashboard is displayed");
            Assert.assertTrue(dashboardPage.verifySuccessfulLogin(), "Login should be successful and dashboard elements should be present");
            
            // Perform logout
            logTestStep("Performing logout");
            dashboardPage.clickLogout();
            
            // Wait for logout to complete
            wait(2000);
            
            // Verify logout (should be back on login page)
            logTestStep("Verifying logout was successful");
            String currentUrl = loginPage.getCurrentUrl();
            Assert.assertTrue(currentUrl.contains("login") || currentUrl.contains("auth"), 
                "Should be logged out and returned to login page");
            
            // Verify login page elements are displayed
            logTestStep("Verifying login page elements after logout");
            Assert.assertTrue(loginPage.verifyLoginPageElements(), "All login page elements should be displayed after logout");
            
            // Take screenshot
            takeTestScreenshot("LogoutFunctionality");
            
            logTestStep("Logout functionality test completed successfully");
            
        } catch (Exception e) {
            logger.error("Test failed: " + e.getMessage());
            throw e;
        }
    }
    
    @Test(description = "Verify dashboard refresh functionality", groups = {"regression"})
    public void testDashboardRefresh() {
        logTestStep("Starting dashboard refresh test");
        
        try {
            // Initialize page objects and login
            loginPage = new LoginPage();
            dashboardPage = new DashboardPage();
            
            logTestStep("Performing login to access dashboard");
            loginPage.navigateToLoginPage();
            loginPage.loginWithDefaultCredentials();
            
            // Verify dashboard elements
            logTestStep("Verifying dashboard elements before refresh");
            Assert.assertTrue(dashboardPage.verifyDashboardPageElements(), "All dashboard elements should be displayed before refresh");
            
            // Refresh dashboard
            logTestStep("Refreshing dashboard page");
            dashboardPage.refreshPage();
            
            // Wait for page load
            wait(2000);
            
            // Verify dashboard elements are still displayed after refresh
            logTestStep("Verifying dashboard elements after refresh");
            Assert.assertTrue(dashboardPage.verifyDashboardPageElements(), "All dashboard elements should still be displayed after refresh");
            
            // Take screenshot
            takeTestScreenshot("DashboardRefresh");
            
            logTestStep("Dashboard refresh test completed successfully");
            
        } catch (Exception e) {
            logger.error("Test failed: " + e.getMessage());
            throw e;
        }
    }
    
    @Test(description = "Verify multiple section navigation in sequence", groups = {"regression"})
    public void testMultipleSectionNavigation() {
        logTestStep("Starting multiple section navigation test");
        
        try {
            // Initialize page objects and login
            loginPage = new LoginPage();
            dashboardPage = new DashboardPage();
            
            logTestStep("Performing login to access dashboard");
            loginPage.navigateToLoginPage();
            loginPage.loginWithDefaultCredentials();
            
            // Navigate to multiple sections in sequence
            logTestStep("Navigating to Admin section");
            dashboardPage.navigateToAdmin();
            wait(1000);
            
            logTestStep("Navigating to PIM section");
            dashboardPage.navigateToPIM();
            wait(1000);
            
            logTestStep("Navigating to Leave section");
            dashboardPage.navigateToLeave();
            wait(1000);
            
            logTestStep("Navigating back to Dashboard");
            dashboardPage.navigateToDashboard();
            wait(1000);
            
            // Verify back on dashboard
            logTestStep("Verifying back on dashboard");
            Assert.assertTrue(dashboardPage.verifyDashboardPageElements(), "Dashboard elements should be displayed after navigation");
            
            // Take screenshot
            takeTestScreenshot("MultipleSectionNavigation");
            
            logTestStep("Multiple section navigation test completed successfully");
            
        } catch (Exception e) {
            logger.error("Test failed: " + e.getMessage());
            throw e;
        }
    }
}
