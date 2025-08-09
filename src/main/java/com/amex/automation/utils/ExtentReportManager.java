package com.amex.automation.utils;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import java.io.File;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class ExtentReportManager {
    private static final Logger logger = LogManager.getLogger(ExtentReportManager.class);
    private static ExtentReports extentReports;
    private static final String REPORTS_DIR = "target/extent-reports";
    private static final DateTimeFormatter DATE_FORMAT = DateTimeFormatter.ofPattern("yyyy-MM-dd_HH-mm-ss");
    
    /**
     * Initialize ExtentReports with configuration
     */
    public static void initializeReport() {
        if (extentReports == null) {
            try {
                // Create reports directory if it doesn't exist
                File reportsDir = new File(REPORTS_DIR);
                if (!reportsDir.exists()) {
                    reportsDir.mkdirs();
                }
                
                // Generate report file name with timestamp
                String timestamp = LocalDateTime.now().format(DATE_FORMAT);
                String reportPath = REPORTS_DIR + "/AmexAutomationReport_" + timestamp + ".html";
                
                // Configure ExtentSparkReporter
                ExtentSparkReporter sparkReporter = new ExtentSparkReporter(reportPath);
                configureSparkReporter(sparkReporter);
                
                // Initialize ExtentReports
                extentReports = new ExtentReports();
                extentReports.attachReporter(sparkReporter);
                
                // Set system information
                setSystemInformation();
                
                logger.info("ExtentReports initialized successfully. Report path: {}", reportPath);
                
            } catch (Exception e) {
                logger.error("Error initializing ExtentReports: {}", e.getMessage(), e);
            }
        }
    }
    
    /**
     * Configure ExtentSparkReporter settings
     */
    private static void configureSparkReporter(ExtentSparkReporter sparkReporter) {
        sparkReporter.config().setTheme(Theme.STANDARD);
        sparkReporter.config().setDocumentTitle("American Express Multi-Locale Test Automation Report");
        sparkReporter.config().setReportName("AmEx Automation Test Results");
        sparkReporter.config().setTimeStampFormat("yyyy-MM-dd HH:mm:ss");
        
        // Custom CSS for better report appearance
        sparkReporter.config().setCss(
            ".r-img { width: 40%; }" +
            ".test-item { padding: 10px; margin: 5px; border-radius: 5px; }" +
            ".test-pass { background-color: #d4edda; border-color: #c3e6cb; }" +
            ".test-fail { background-color: #f8d7da; border-color: #f5c6cb; }" +
            ".test-skip { background-color: #fff3cd; border-color: #ffeaa7; }"
        );
        
        // Custom JavaScript for interactive features
        sparkReporter.config().setJs(
            "document.addEventListener('DOMContentLoaded', function() {" +
            "  console.log('American Express Test Automation Report Loaded');" +
            "});"
        );
    }
    
    /**
     * Set system information in the report
     */
    private static void setSystemInformation() {
        extentReports.setSystemInfo("Application", "American Express Website");
        extentReports.setSystemInfo("Test Type", "Multi-Locale Cross-Browser Testing");
        extentReports.setSystemInfo("Framework", "Selenium WebDriver + TestNG");
        extentReports.setSystemInfo("Java Version", System.getProperty("java.version"));
        extentReports.setSystemInfo("Operating System", System.getProperty("os.name"));
        extentReports.setSystemInfo("User", System.getProperty("user.name"));
        extentReports.setSystemInfo("Environment", ConfigurationManager.getEnvironment());
        extentReports.setSystemInfo("Default Browser", ConfigurationManager.getDefaultBrowser());
        extentReports.setSystemInfo("Test Execution Time", LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss")));
    }
    
    /**
     * Create a new test in the report
     */
    public static ExtentTest createTest(String testName, String description) {
        if (extentReports == null) {
            initializeReport();
        }
        
        ExtentTest test = extentReports.createTest(testName, description);
        logger.debug("Created ExtentTest: {}", testName);
        return test;
    }
    
    /**
     * Create a new test with category
     */
    public static ExtentTest createTest(String testName, String description, String category) {
        ExtentTest test = createTest(testName, description);
        test.assignCategory(category);
        logger.debug("Created ExtentTest: {} with category: {}", testName, category);
        return test;
    }
    
    /**
     * Create a child test (for data-driven tests)
     */
    public static ExtentTest createChildTest(ExtentTest parentTest, String childTestName, String description) {
        ExtentTest childTest = parentTest.createNode(childTestName, description);
        logger.debug("Created child ExtentTest: {} under parent: {}", childTestName, parentTest.getModel().getName());
        return childTest;
    }
    
    /**
     * Flush the report (save all test information)
     */
    public static void flushReport() {
        if (extentReports != null) {
            extentReports.flush();
            logger.info("ExtentReports flushed successfully");
        }
    }
    
    /**
     * Get the ExtentReports instance
     */
    public static ExtentReports getExtentReports() {
        if (extentReports == null) {
            initializeReport();
        }
        return extentReports;
    }
    
    /**
     * Add screenshot to test
     */
    public static void addScreenshot(ExtentTest test, String screenshotPath, String title) {
        try {
            if (test != null && screenshotPath != null) {
                test.addScreenCaptureFromPath(screenshotPath, title);
                logger.debug("Screenshot added to test: {}", title);
            }
        } catch (Exception e) {
            logger.error("Error adding screenshot to test: {}", e.getMessage());
        }
    }
    
    /**
     * Log test step with timestamp
     */
    public static void logStep(ExtentTest test, String stepDescription) {
        if (test != null) {
            String timestamp = LocalDateTime.now().format(DateTimeFormatter.ofPattern("HH:mm:ss"));
            test.info("[" + timestamp + "] " + stepDescription);
        }
    }
    
    /**
     * Log browser and locale information
     */
    public static void logEnvironmentInfo(ExtentTest test, String browser, String locale) {
        if (test != null) {
            test.info("Browser: " + browser);
            test.info("Locale: " + locale);
            test.info("URL: " + ConfigurationManager.getLocaleUrl(locale));
            test.info("Expected Language: " + ConfigurationManager.getLocaleLanguage(locale));
            test.info("Expected Currency: " + ConfigurationManager.getLocaleCurrency(locale));
        }
    }
    
    /**
     * Mark test as passed with details
     */
    public static void markTestPassed(ExtentTest test, String message) {
        if (test != null) {
            test.pass(message);
            logger.debug("Test marked as passed: {}", message);
        }
    }
    
    /**
     * Mark test as failed with details
     */
    public static void markTestFailed(ExtentTest test, String message, Throwable throwable) {
        if (test != null) {
            test.fail(message);
            if (throwable != null) {
                test.fail(throwable);
            }
            logger.debug("Test marked as failed: {}", message);
        }
    }
    
    /**
     * Mark test as skipped with details
     */
    public static void markTestSkipped(ExtentTest test, String message) {
        if (test != null) {
            test.skip(message);
            logger.debug("Test marked as skipped: {}", message);
        }
    }
    
    /**
     * Get report file path
     */
    public static String getReportPath() {
        String timestamp = LocalDateTime.now().format(DATE_FORMAT);
        return REPORTS_DIR + "/AmexAutomationReport_" + timestamp + ".html";
    }
    
    /**
     * Clean up old reports (keep only last 10 reports)
     */
    public static void cleanupOldReports() {
        try {
            File reportsDir = new File(REPORTS_DIR);
            if (reportsDir.exists() && reportsDir.isDirectory()) {
                File[] reportFiles = reportsDir.listFiles((dir, name) -> name.startsWith("AmexAutomationReport_") && name.endsWith(".html"));
                
                if (reportFiles != null && reportFiles.length > 10) {
                    // Sort by last modified date
                    java.util.Arrays.sort(reportFiles, (f1, f2) -> Long.compare(f1.lastModified(), f2.lastModified()));
                    
                    // Delete oldest files, keep only last 10
                    for (int i = 0; i < reportFiles.length - 10; i++) {
                        if (reportFiles[i].delete()) {
                            logger.debug("Deleted old report: {}", reportFiles[i].getName());
                        }
                    }
                }
            }
        } catch (Exception e) {
            logger.error("Error cleaning up old reports: {}", e.getMessage());
        }
    }
} 