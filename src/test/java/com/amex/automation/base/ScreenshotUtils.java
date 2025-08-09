package com.amex.automation.base;

import org.apache.commons.io.FileUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import java.io.File;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class ScreenshotUtils {
    private static final Logger logger = LogManager.getLogger(ScreenshotUtils.class);
    private static final String SCREENSHOTS_DIR = "target/screenshots";
    private static final DateTimeFormatter DATE_FORMAT = DateTimeFormatter.ofPattern("yyyy-MM-dd_HH-mm-ss-SSS");
    
    /**
     * Take screenshot and save to file
     */
    public static String takeScreenshot(WebDriver driver, String screenshotName) {
        try {
            // Create screenshots directory if it doesn't exist
            File screenshotsDir = new File(SCREENSHOTS_DIR);
            if (!screenshotsDir.exists()) {
                screenshotsDir.mkdirs();
            }
            
            // Generate unique filename with timestamp
            String timestamp = LocalDateTime.now().format(DATE_FORMAT);
            String fileName = screenshotName + "_" + timestamp + ".png";
            String filePath = SCREENSHOTS_DIR + File.separator + fileName;
            
            // Take screenshot
            TakesScreenshot takesScreenshot = (TakesScreenshot) driver;
            File sourceFile = takesScreenshot.getScreenshotAs(OutputType.FILE);
            File destFile = new File(filePath);
            
            // Copy screenshot to destination
            FileUtils.copyFile(sourceFile, destFile);
            
            logger.info("Screenshot saved: {}", filePath);
            return filePath;
            
        } catch (Exception e) {
            logger.error("Error taking screenshot: {}", e.getMessage(), e);
            return null;
        }
    }
    
    /**
     * Take screenshot with custom directory
     */
    public static String takeScreenshot(WebDriver driver, String screenshotName, String customDir) {
        try {
            // Create custom directory if it doesn't exist
            File customDirectory = new File(customDir);
            if (!customDirectory.exists()) {
                customDirectory.mkdirs();
            }
            
            // Generate unique filename with timestamp
            String timestamp = LocalDateTime.now().format(DATE_FORMAT);
            String fileName = screenshotName + "_" + timestamp + ".png";
            String filePath = customDir + File.separator + fileName;
            
            // Take screenshot
            TakesScreenshot takesScreenshot = (TakesScreenshot) driver;
            File sourceFile = takesScreenshot.getScreenshotAs(OutputType.FILE);
            File destFile = new File(filePath);
            
            // Copy screenshot to destination
            FileUtils.copyFile(sourceFile, destFile);
            
            logger.info("Screenshot saved to custom directory: {}", filePath);
            return filePath;
            
        } catch (Exception e) {
            logger.error("Error taking screenshot to custom directory: {}", e.getMessage(), e);
            return null;
        }
    }
    
    /**
     * Get screenshot as base64 string (for HTML reports)
     */
    public static String getScreenshotAsBase64(WebDriver driver) {
        try {
            TakesScreenshot takesScreenshot = (TakesScreenshot) driver;
            return takesScreenshot.getScreenshotAs(OutputType.BASE64);
        } catch (Exception e) {
            logger.error("Error getting screenshot as base64: {}", e.getMessage(), e);
            return null;
        }
    }
    
    /**
     * Take screenshot and return as byte array
     */
    public static byte[] getScreenshotAsBytes(WebDriver driver) {
        try {
            TakesScreenshot takesScreenshot = (TakesScreenshot) driver;
            return takesScreenshot.getScreenshotAs(OutputType.BYTES);
        } catch (Exception e) {
            logger.error("Error getting screenshot as bytes: {}", e.getMessage(), e);
            return null;
        }
    }
    
    /**
     * Clean up old screenshots (keep only last 50 screenshots)
     */
    public static void cleanupOldScreenshots() {
        try {
            File screenshotsDir = new File(SCREENSHOTS_DIR);
            if (screenshotsDir.exists() && screenshotsDir.isDirectory()) {
                File[] screenshotFiles = screenshotsDir.listFiles((dir, name) -> name.endsWith(".png"));
                
                if (screenshotFiles != null && screenshotFiles.length > 50) {
                    // Sort by last modified date
                    java.util.Arrays.sort(screenshotFiles, (f1, f2) -> Long.compare(f1.lastModified(), f2.lastModified()));
                    
                    // Delete oldest files, keep only last 50
                    for (int i = 0; i < screenshotFiles.length - 50; i++) {
                        if (screenshotFiles[i].delete()) {
                            logger.debug("Deleted old screenshot: {}", screenshotFiles[i].getName());
                        }
                    }
                }
            }
        } catch (Exception e) {
            logger.error("Error cleaning up old screenshots: {}", e.getMessage());
        }
    }
    
    /**
     * Create screenshots directory if it doesn't exist
     */
    public static void ensureScreenshotsDirectoryExists() {
        File screenshotsDir = new File(SCREENSHOTS_DIR);
        if (!screenshotsDir.exists()) {
            screenshotsDir.mkdirs();
            logger.debug("Created screenshots directory: {}", SCREENSHOTS_DIR);
        }
    }
    
    /**
     * Get screenshots directory path
     */
    public static String getScreenshotsDirectory() {
        return SCREENSHOTS_DIR;
    }
} 