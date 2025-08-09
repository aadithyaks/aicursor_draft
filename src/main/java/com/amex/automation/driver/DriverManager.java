package com.amex.automation.driver;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import java.time.Duration;
import java.util.HashMap;
import java.util.Map;

public class DriverManager {
    private static final Logger logger = LogManager.getLogger(DriverManager.class);
    private static final ThreadLocal<WebDriver> driverThreadLocal = new ThreadLocal<>();
    private static final ThreadLocal<String> browserThreadLocal = new ThreadLocal<>();
    private static final ThreadLocal<String> localeThreadLocal = new ThreadLocal<>();

    /**
     * Initialize WebDriver for specific browser and locale
     */
    public static void initializeDriver(String browserName, String locale) {
        logger.info("Initializing {} driver for locale: {}", browserName, locale);
        
        browserThreadLocal.set(browserName);
        localeThreadLocal.set(locale);
        
        WebDriver driver = createDriver(browserName, locale);
        configureDriver(driver);
        driverThreadLocal.set(driver);
        
        logger.info("Driver initialized successfully: {} for locale: {}", browserName, locale);
    }

    /**
     * Get current WebDriver instance
     */
    public static WebDriver getDriver() {
        WebDriver driver = driverThreadLocal.get();
        if (driver == null) {
            throw new RuntimeException("WebDriver is not initialized for this thread");
        }
        return driver;
    }

    /**
     * Get current browser name
     */
    public static String getCurrentBrowser() {
        return browserThreadLocal.get();
    }

    /**
     * Get current locale
     */
    public static String getCurrentLocale() {
        return localeThreadLocal.get();
    }

    /**
     * Quit driver and clean up thread local variables
     */
    public static void quitDriver() {
        WebDriver driver = driverThreadLocal.get();
        if (driver != null) {
            logger.info("Quitting {} driver for locale: {}", getCurrentBrowser(), getCurrentLocale());
            driver.quit();
            driverThreadLocal.remove();
            browserThreadLocal.remove();
            localeThreadLocal.remove();
        }
    }

    /**
     * Create WebDriver instance based on browser name and locale
     */
    private static WebDriver createDriver(String browserName, String locale) {
        return switch (browserName.toLowerCase()) {
            case "chrome" -> createChromeDriver(locale, false);
            case "chrome_headless" -> createChromeDriver(locale, true);
            case "firefox" -> createFirefoxDriver(locale, false);
            case "firefox_headless" -> createFirefoxDriver(locale, true);
            case "edge" -> createEdgeDriver(locale, false);
            case "edge_headless" -> createEdgeDriver(locale, true);
            default -> {
                logger.warn("Unsupported browser: {}. Defaulting to Chrome", browserName);
                yield createChromeDriver(locale, false);
            }
        };
    }

    /**
     * Create Chrome WebDriver with locale-specific configuration
     */
    private static WebDriver createChromeDriver(String locale, boolean headless) {
        WebDriverManager.chromedriver().setup();
        
        ChromeOptions options = new ChromeOptions();
        
        // Basic Chrome options
        options.addArguments("--disable-blink-features=AutomationControlled");
        options.addArguments("--disable-extensions");
        options.addArguments("--no-sandbox");
        options.addArguments("--disable-dev-shm-usage");
        options.addArguments("--disable-gpu");
        options.addArguments("--remote-allow-origins=*");
        options.addArguments("--window-size=1920,1080");
        
        if (headless) {
            options.addArguments("--headless=new");
        }
        
        // Locale-specific preferences
        Map<String, Object> prefs = new HashMap<>();
        prefs.put("intl.accept_languages", getLanguageCode(locale));
        prefs.put("profile.default_content_setting_values.notifications", 2);
        prefs.put("profile.default_content_settings.popups", 0);
        options.setExperimentalOption("prefs", prefs);
        
        // Set user agent with locale information
        options.addArguments("--lang=" + getLanguageCode(locale));
        
        logger.debug("Chrome options configured for locale: {}", locale);
        return new ChromeDriver(options);
    }

    /**
     * Create Firefox WebDriver with locale-specific configuration
     */
    private static WebDriver createFirefoxDriver(String locale, boolean headless) {
        WebDriverManager.firefoxdriver().setup();
        
        FirefoxOptions options = new FirefoxOptions();
        
        if (headless) {
            options.addArguments("--headless");
        }
        
        // Locale-specific preferences
        options.addPreference("intl.accept_languages", getLanguageCode(locale));
        options.addPreference("dom.webnotifications.enabled", false);
        options.addPreference("dom.push.enabled", false);
        
        logger.debug("Firefox options configured for locale: {}", locale);
        return new FirefoxDriver(options);
    }

    /**
     * Create Edge WebDriver with locale-specific configuration
     */
    private static WebDriver createEdgeDriver(String locale, boolean headless) {
        WebDriverManager.edgedriver().setup();
        
        EdgeOptions options = new EdgeOptions();
        
        // Basic Edge options
        options.addArguments("--disable-blink-features=AutomationControlled");
        options.addArguments("--disable-extensions");
        options.addArguments("--no-sandbox");
        options.addArguments("--disable-dev-shm-usage");
        options.addArguments("--window-size=1920,1080");
        
        if (headless) {
            options.addArguments("--headless");
        }
        
        // Locale-specific preferences
        Map<String, Object> prefs = new HashMap<>();
        prefs.put("intl.accept_languages", getLanguageCode(locale));
        prefs.put("profile.default_content_setting_values.notifications", 2);
        options.setExperimentalOption("prefs", prefs);
        
        options.addArguments("--lang=" + getLanguageCode(locale));
        
        logger.debug("Edge options configured for locale: {}", locale);
        return new EdgeDriver(options);
    }

    /**
     * Configure common WebDriver settings
     */
    private static void configureDriver(WebDriver driver) {
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(60));
        driver.manage().timeouts().scriptTimeout(Duration.ofSeconds(30));
        
        logger.debug("WebDriver configured with standard timeouts and window settings");
    }

    /**
     * Get language code for locale
     */
    private static String getLanguageCode(String locale) {
        return switch (locale.toUpperCase()) {
            case "US", "CANADA", "UK", "AUSTRALIA", "INDIA" -> "en";
            case "GERMANY" -> "de";
            case "FRANCE" -> "fr";
            case "JAPAN" -> "ja";
            default -> "en";
        };
    }

    /**
     * Check if driver is initialized
     */
    public static boolean isDriverInitialized() {
        return driverThreadLocal.get() != null;
    }

    /**
     * Get driver capabilities information
     */
    public static String getDriverInfo() {
        if (isDriverInitialized()) {
            return String.format("Browser: %s, Locale: %s", getCurrentBrowser(), getCurrentLocale());
        }
        return "Driver not initialized";
    }
} 