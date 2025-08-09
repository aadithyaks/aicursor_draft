package com.amex.automation.base;

import com.amex.automation.driver.DriverManager;
import com.amex.automation.utils.ConfigurationManager;
import com.amex.automation.utils.ExtentReportManager;
import com.amex.automation.pages.HomePage;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.testng.ITestResult;
import org.testng.annotations.*;
import java.lang.reflect.Method;

public class BaseTest {
    protected static final Logger logger = LogManager.getLogger(BaseTest.class);
    protected HomePage homePage;
    protected ExtentTest extentTest;
    
    @Parameters({"browser", "locale"})
    @BeforeMethod(alwaysRun = true)
    public void setUp(@Optional("chrome") String browser, @Optional("US") String locale, Method method) {
        logger.info("Starting test setup for browser: {} and locale: {}", browser, locale);
        
        try {
            // Initialize WebDriver
            DriverManager.initializeDriver(browser, locale);
            
            // Initialize page objects
            homePage = new HomePage(DriverManager.getDriver());
            
            // Initialize ExtentReports test
            String testName = method.getName() + "_" + locale + "_" + browser;
            extentTest = ExtentReportManager.createTest(testName, 
                "Testing American Express website for locale: " + locale + " on browser: " + browser);
            
            extentTest.info("Test setup completed successfully");
            extentTest.info("Driver Info: " + DriverManager.getDriverInfo());
            
            logger.info("Test setup completed successfully for: {}", testName);
            
        } catch (Exception e) {
            logger.error("Error during test setup: {}", e.getMessage(), e);
            if (extentTest != null) {
                extentTest.fail("Test setup failed: " + e.getMessage());
            }
            throw new RuntimeException("Test setup failed", e);
        }
    }

    @AfterMethod(alwaysRun = true)
    public void tearDown(ITestResult result) {
        logger.info("Starting test teardown");
        
        try {
            // Log test result in ExtentReports
            if (extentTest != null) {
                switch (result.getStatus()) {
                    case ITestResult.SUCCESS:
                        extentTest.pass("Test passed successfully");
                        break;
                    case ITestResult.FAILURE:
                        extentTest.fail("Test failed: " + result.getThrowable().getMessage());
                        // Take screenshot on failure
                        takeScreenshotOnFailure();
                        break;
                    case ITestResult.SKIP:
                        extentTest.skip("Test was skipped: " + result.getThrowable().getMessage());
                        break;
                }
                
                extentTest.info("Test execution completed");
            }
            
            // Take final screenshot if test failed
            if (result.getStatus() == ITestResult.FAILURE) {
                logger.error("Test failed: {}", result.getThrowable().getMessage());
            }
            
        } catch (Exception e) {
            logger.error("Error during test teardown logging: {}", e.getMessage());
        } finally {
            // Always quit the driver
            try {
                DriverManager.quitDriver();
                logger.info("WebDriver quit successfully");
            } catch (Exception e) {
                logger.error("Error quitting WebDriver: {}", e.getMessage());
            }
        }
    }

    @BeforeSuite(alwaysRun = true)
    public void beforeSuite() {
        logger.info("Starting test suite execution");
        ExtentReportManager.initializeReport();
        logger.info("ExtentReports initialized");
    }

    @AfterSuite(alwaysRun = true)
    public void afterSuite() {
        logger.info("Test suite execution completed");
        ExtentReportManager.flushReport();
        logger.info("ExtentReports flushed and saved");
    }

    /**
     * Navigate to American Express homepage for current locale
     */
    protected void navigateToHomePage() {
        String locale = DriverManager.getCurrentLocale();
        String url = ConfigurationManager.getLocaleUrl(locale);
        
        logger.info("Navigating to homepage for locale: {} at URL: {}", locale, url);
        extentTest.info("Navigating to: " + url);
        
        homePage.navigateToHomePage(url);
        
        extentTest.info("Successfully navigated to homepage");
    }

    /**
     * Get current locale configuration
     */
    protected String getCurrentLocale() {
        return DriverManager.getCurrentLocale();
    }

    /**
     * Get current browser name
     */
    protected String getCurrentBrowser() {
        return DriverManager.getCurrentBrowser();
    }

    /**
     * Log test step
     */
    protected void logStep(String stepDescription) {
        logger.info("Test Step: {}", stepDescription);
        if (extentTest != null) {
            extentTest.info(stepDescription);
        }
    }

    /**
     * Log test assertion
     */
    protected void logAssertion(String assertionDescription, boolean result) {
        logger.info("Assertion: {} - Result: {}", assertionDescription, result ? "PASS" : "FAIL");
        if (extentTest != null) {
            if (result) {
                extentTest.pass(assertionDescription);
            } else {
                extentTest.fail(assertionDescription);
            }
        }
    }

    /**
     * Take screenshot on test failure
     */
    private void takeScreenshotOnFailure() {
        try {
            if (DriverManager.isDriverInitialized()) {
                String screenshotPath = takeScreenshot("test_failure");
                if (extentTest != null && screenshotPath != null) {
                    extentTest.addScreenCaptureFromPath(screenshotPath, "Test Failure Screenshot");
                }
            }
        } catch (Exception e) {
            logger.error("Failed to take screenshot on test failure: {}", e.getMessage());
        }
    }

    /**
     * Take screenshot with custom name
     */
    protected String takeScreenshot(String screenshotName) {
        try {
            return ScreenshotUtils.takeScreenshot(DriverManager.getDriver(), screenshotName);
        } catch (Exception e) {
            logger.error("Failed to take screenshot: {}", e.getMessage());
            return null;
        }
    }

    /**
     * Wait for specified duration
     */
    protected void waitFor(int seconds) {
        try {
            Thread.sleep(seconds * 1000L);
            logger.debug("Waited for {} seconds", seconds);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            logger.warn("Wait interrupted: {}", e.getMessage());
        }
    }

    /**
     * Get test data for current locale
     */
    protected String getTestDataForLocale(String key) {
        return ConfigurationManager.getLocaleTestData(getCurrentLocale(), key);
    }

    /**
     * Verify if we're testing the expected locale
     */
    protected boolean isCorrectLocale() {
        String currentUrl = DriverManager.getDriver().getCurrentUrl();
        String expectedUrl = ConfigurationManager.getLocaleUrl(getCurrentLocale());
        
        boolean isCorrect = currentUrl.contains(expectedUrl) || 
                           expectedUrl.contains(currentUrl.split("\\?")[0]); // Remove query parameters
        
        logger.debug("URL verification - Current: {}, Expected: {}, Match: {}", 
                    currentUrl, expectedUrl, isCorrect);
        
        return isCorrect;
    }
} 