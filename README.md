# OrangeHRM Test Automation Framework

A comprehensive Java-based test automation framework using Playwright for testing the OrangeHRM application.

## 🚀 Features

- **Playwright Integration**: Modern browser automation with support for Chromium, Firefox, and WebKit
- **Page Object Model**: Well-structured page objects for maintainable test code
- **ExtentReports**: Rich HTML reports with screenshots and detailed test information
- **TestNG**: Powerful testing framework with parallel execution support
- **Comprehensive Logging**: Log4j2 integration for detailed test execution logs
- **Screenshot Capture**: Automatic screenshots on test success, failure, and skip
- **Video Recording**: Optional video recording of test execution
- **Configuration Management**: Flexible configuration through properties files
- **Test Categories**: Organized test execution with smoke and regression test suites

## 🏗️ Framework Structure

```
src/
├── main/java/com/qa/orangehrm/
│   ├── constants/
│   │   └── AppConstants.java          # Application constants and expected data
│   ├── factory/
│   │   └── DriverFactory.java         # WebDriver factory and management
│   ├── pages/
│   │   ├── BasePage.java              # Base page with common methods
│   │   ├── LoginPage.java             # Login page object
│   │   └── DashboardPage.java         # Dashboard page object
│   └── utils/
│       ├── ConfigReader.java          # Configuration file reader
│       ├── ExtentManager.java         # ExtentReports management
│       └── ScreenshotUtil.java        # Screenshot utilities
├── test/java/com/qa/orangehrm/
│   ├── base/
│   │   └── BaseTest.java              # Base test class
│   └── tests/
│       ├── LoginTest.java             # Login functionality tests
│       └── DashboardTest.java         # Dashboard functionality tests
└── test/resources/
    ├── config/
    │   └── config.properties          # Configuration properties
    └── testrunners/
        ├── testng-regression.xml      # Regression test suite
        └── testng-smoke.xml           # Smoke test suite
```

## 🛠️ Prerequisites

- Java 11 or higher
- Maven 3.6 or higher
- Playwright browsers (automatically installed)

## 📦 Installation

1. **Clone the repository**:
   ```bash
   git clone <repository-url>
   cd playwright-framework
   ```

2. **Install dependencies**:
   ```bash
   mvn clean install
   ```

3. **Install Playwright browsers**:
   ```bash
   mvn exec:java -e -Dexec.mainClass=com.microsoft.playwright.CLI -Dexec.args="install"
   ```

## 🚀 Running Tests

### Run All Tests
```bash
mvn clean test
```

### Run Smoke Tests Only
```bash
mvn clean test -DsuiteXmlFile=src/test/resources/testrunners/testng-smoke.xml
```

### Run Regression Tests Only
```bash
mvn clean test -DsuiteXmlFile=src/test/resources/testrunners/testng-regression.xml
```

### Run Specific Test Class
```bash
mvn clean test -Dtest=LoginTest
```

### Run Specific Test Method
```bash
mvn clean test -Dtest=LoginTest#testSuccessfulLogin
```

### Run Tests with Specific Groups
```bash
mvn clean test -Dgroups=smoke
mvn clean test -Dgroups=regression
```

## ⚙️ Configuration

The framework uses `src/test/resources/config/config.properties` for configuration:

```properties
# Application Configuration
baseUrl=https://opensource-demo.orangehrmlive.com
username=Admin
password=admin123

# Browser Configuration
browser=chromium
headless=false
slowMo=1000

# Timeout Configuration
timeout=10
implicitWait=10
pageLoadTimeout=30
```

## 📊 Test Reports

### ExtentReports
- **Location**: `test-output/ExtentReport_<timestamp>.html`
- **Features**: 
  - Test execution summary
  - Screenshots on failure/success
  - Detailed test logs
  - System information
  - Test categories and groups

### TestNG Reports
- **Location**: `test-output/index.html`
- **Features**: 
  - Test execution results
  - Test method details
  - Execution time statistics

## 🧪 Test Categories

### Smoke Tests
- Critical functionality validation
- Quick execution for CI/CD pipelines
- Essential user workflows

### Regression Tests
- Comprehensive functionality testing
- All test scenarios
- Thorough validation

## 📸 Screenshot and Video Features

### Screenshots
- **Automatic Capture**: On test success, failure, and skip
- **Manual Capture**: Available through utility methods
- **Storage**: Organized by test name and timestamp

### Video Recording
- **Automatic Recording**: Enabled by default
- **Storage**: `videos/` directory
- **Quality**: 1920x1080 resolution

## 🔧 Customization

### Adding New Page Objects
1. Create a new class extending `BasePage`
2. Define page elements as private static final strings
3. Implement page-specific methods
4. Add verification methods for assertions

### Adding New Tests
1. Create a new test class extending `BaseTest`
2. Use `@Test` annotation with appropriate groups
3. Follow the established test structure
4. Use page objects for interactions

### Configuration Updates
1. Modify `config.properties` for new settings
2. Update `AppConstants.java` for new constants
3. Add new configuration methods in `ConfigReader.java`

## 📝 Test Writing Guidelines

### Test Structure
```java
@Test(description = "Test description", groups = {"smoke", "regression"})
public void testMethodName() {
    logTestStep("Starting test step");
    
    try {
        // Test implementation
        logTestStep("Test step completed");
        
    } catch (Exception e) {
        logger.error("Test failed: " + e.getMessage());
        throw e;
    }
}
```

### Page Object Methods
```java
// Navigation
pageObject.navigateToPage();

// Actions
pageObject.performAction();

// Verifications
pageObject.verifyElement();
```

## 🚨 Troubleshooting

### Common Issues

1. **Browser Installation**:
   ```bash
   mvn exec:java -e -Dexec.mainClass=com.microsoft.playwright.CLI -Dexec.args="install"
   ```

2. **Permission Issues**:
   - Ensure write permissions for `screenshots/` and `videos/` directories
   - Check Java and Maven installation

3. **Test Failures**:
   - Check application accessibility
   - Verify element selectors
   - Review test data and credentials

### Debug Mode
Enable debug logging by setting log level in `config.properties`:
```properties
logLevel=DEBUG
```

## 📚 API Reference

### BasePage Methods
- `waitForElementVisible(String selector)`
- `click(String selector)`
- `type(String selector, String text)`
- `getText(String selector)`
- `isElementVisible(String selector)`
- `takeScreenshot(String testName)`

### BaseTest Methods
- `logTestStep(String step)`
- `logTestData(String data)`
- `takeTestScreenshot(String description)`
- `wait(int milliseconds)`

### Utility Methods
- `ConfigReader.getInstance().getProperty(String key)`
- `ExtentManager.logInfo(String message)`
- `ScreenshotUtil.takeScreenshot(Page page, String testName)`

## 🤝 Contributing

1. Follow the established code structure
2. Add appropriate documentation
3. Include test coverage for new features
4. Follow naming conventions
5. Add appropriate test groups and descriptions

## 📄 License

This project is licensed under the MIT License - see the LICENSE file for details.

## 🆘 Support

For support and questions:
- Create an issue in the repository
- Review the troubleshooting section
- Check the configuration examples
- Refer to Playwright and TestNG documentation

## 🔄 Version History

- **v1.0.0**: Initial framework release
  - Basic Playwright integration
  - Page Object Model implementation
  - ExtentReports integration
  - Comprehensive test coverage for OrangeHRM
