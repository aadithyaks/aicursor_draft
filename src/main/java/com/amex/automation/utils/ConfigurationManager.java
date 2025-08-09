package com.amex.automation.utils;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import java.io.InputStream;
import java.util.HashMap;
import java.util.Map;
import java.util.stream.StreamSupport;
import java.util.Spliterators;
import java.util.Spliterator;

public class ConfigurationManager {
    private static final Logger logger = LogManager.getLogger(ConfigurationManager.class);
    private static final ObjectMapper objectMapper = new ObjectMapper();
    private static JsonNode localesConfig;
    private static JsonNode browsersConfig;
    private static final Map<String, String> systemProperties = new HashMap<>();
    
    static {
        loadConfigurations();
        loadSystemProperties();
    }

    /**
     * Load locale and browser configurations from JSON files
     */
    private static void loadConfigurations() {
        try {
            // Load locales configuration
            InputStream localesStream = ConfigurationManager.class.getClassLoader()
                    .getResourceAsStream("config/locales.json");
            if (localesStream != null) {
                localesConfig = objectMapper.readTree(localesStream);
                logger.info("Locales configuration loaded successfully");
            } else {
                logger.error("Locales configuration file not found");
            }

            // Load browsers configuration
            InputStream browsersStream = ConfigurationManager.class.getClassLoader()
                    .getResourceAsStream("config/browsers.json");
            if (browsersStream != null) {
                browsersConfig = objectMapper.readTree(browsersStream);
                logger.info("Browsers configuration loaded successfully");
            } else {
                logger.error("Browsers configuration file not found");
            }

        } catch (Exception e) {
            logger.error("Error loading configurations: {}", e.getMessage(), e);
        }
    }

    /**
     * Load system properties for configuration override
     */
    private static void loadSystemProperties() {
        systemProperties.put("browser", System.getProperty("browser", "chrome"));
        systemProperties.put("locale", System.getProperty("locale", "US"));
        systemProperties.put("headless", System.getProperty("headless", "false"));
        systemProperties.put("timeout", System.getProperty("timeout", "30"));
        systemProperties.put("environment", System.getProperty("environment", "production"));
        
        logger.info("System properties loaded: {}", systemProperties);
    }

    /**
     * Get URL for specific locale
     */
    public static String getLocaleUrl(String locale) {
        try {
            JsonNode localeNode = localesConfig.get("locales").get(locale.toUpperCase());
            if (localeNode != null) {
                String url = localeNode.get("url").asText();
                logger.debug("URL for locale {}: {}", locale, url);
                return url;
            }
        } catch (Exception e) {
            logger.error("Error getting URL for locale {}: {}", locale, e.getMessage());
        }
        
        // Default to US if locale not found
        logger.warn("Locale {} not found, defaulting to US", locale);
        return "https://www.americanexpress.com";
    }

    /**
     * Get language code for specific locale
     */
    public static String getLocaleLanguage(String locale) {
        try {
            JsonNode localeNode = localesConfig.get("locales").get(locale.toUpperCase());
            if (localeNode != null) {
                return localeNode.get("language").asText();
            }
        } catch (Exception e) {
            logger.error("Error getting language for locale {}: {}", locale, e.getMessage());
        }
        return "en-US";
    }

    /**
     * Get country name for specific locale
     */
    public static String getLocaleCountry(String locale) {
        try {
            JsonNode localeNode = localesConfig.get("locales").get(locale.toUpperCase());
            if (localeNode != null) {
                return localeNode.get("country").asText();
            }
        } catch (Exception e) {
            logger.error("Error getting country for locale {}: {}", locale, e.getMessage());
        }
        return "United States";
    }

    /**
     * Get currency for specific locale
     */
    public static String getLocaleCurrency(String locale) {
        try {
            JsonNode localeNode = localesConfig.get("locales").get(locale.toUpperCase());
            if (localeNode != null) {
                return localeNode.get("currency").asText();
            }
        } catch (Exception e) {
            logger.error("Error getting currency for locale {}: {}", locale, e.getMessage());
        }
        return "USD";
    }

    /**
     * Get expected title for specific locale
     */
    public static String getLocaleExpectedTitle(String locale) {
        try {
            JsonNode localeNode = localesConfig.get("locales").get(locale.toUpperCase());
            if (localeNode != null) {
                return localeNode.get("expectedTitle").asText();
            }
        } catch (Exception e) {
            logger.error("Error getting expected title for locale {}: {}", locale, e.getMessage());
        }
        return "Credit Cards, Rewards & Banking | American Express";
    }

    /**
     * Get login button text for specific locale
     */
    public static String getLocaleLoginText(String locale) {
        try {
            JsonNode localeNode = localesConfig.get("locales").get(locale.toUpperCase());
            if (localeNode != null) {
                return localeNode.get("loginButtonText").asText();
            }
        } catch (Exception e) {
            logger.error("Error getting login text for locale {}: {}", locale, e.getMessage());
        }
        return "Log In";
    }

    /**
     * Get sign up text for specific locale
     */
    public static String getLocaleSignUpText(String locale) {
        try {
            JsonNode localeNode = localesConfig.get("locales").get(locale.toUpperCase());
            if (localeNode != null) {
                return localeNode.get("signUpText").asText();
            }
        } catch (Exception e) {
            logger.error("Error getting sign up text for locale {}: {}", locale, e.getMessage());
        }
        return "Become a Member";
    }

    /**
     * Get browser configuration
     */
    public static JsonNode getBrowserConfig(String browserName) {
        try {
            JsonNode browserNode = browsersConfig.get("browsers").get(browserName.toLowerCase());
            if (browserNode != null) {
                logger.debug("Browser config for {}: {}", browserName, browserNode);
                return browserNode;
            }
        } catch (Exception e) {
            logger.error("Error getting browser config for {}: {}", browserName, e.getMessage());
        }
        
        logger.warn("Browser {} not found, using default chrome config", browserName);
        return browsersConfig.get("browsers").get("chrome");
    }

    /**
     * Get default browser name
     */
    public static String getDefaultBrowser() {
        String browser = systemProperties.get("browser");
        if (browser != null) {
            return browser;
        }
        
        try {
            return browsersConfig.get("defaultBrowser").asText();
        } catch (Exception e) {
            logger.error("Error getting default browser: {}", e.getMessage());
            return "chrome";
        }
    }

    /**
     * Get default timeout value
     */
    public static int getDefaultTimeout() {
        try {
            String timeoutStr = systemProperties.get("timeout");
            if (timeoutStr != null) {
                return Integer.parseInt(timeoutStr);
            }
            return browsersConfig.get("defaultTimeout").asInt();
        } catch (Exception e) {
            logger.error("Error getting default timeout: {}", e.getMessage());
            return 30;
        }
    }

    /**
     * Get implicit wait timeout
     */
    public static int getImplicitWait() {
        try {
            return browsersConfig.get("implicitWait").asInt();
        } catch (Exception e) {
            logger.error("Error getting implicit wait: {}", e.getMessage());
            return 10;
        }
    }

    /**
     * Get page load timeout
     */
    public static int getPageLoadTimeout() {
        try {
            return browsersConfig.get("pageLoadTimeout").asInt();
        } catch (Exception e) {
            logger.error("Error getting page load timeout: {}", e.getMessage());
            return 60;
        }
    }

    /**
     * Check if running in headless mode
     */
    public static boolean isHeadless() {
        return Boolean.parseBoolean(systemProperties.get("headless"));
    }

    /**
     * Get environment (for future use with different environments)
     */
    public static String getEnvironment() {
        return systemProperties.get("environment");
    }

    /**
     * Get test data for specific locale and key
     */
    public static String getLocaleTestData(String locale, String key) {
        try {
            JsonNode localeNode = localesConfig.get("locales").get(locale.toUpperCase());
            if (localeNode != null && localeNode.has(key)) {
                return localeNode.get(key).asText();
            }
        } catch (Exception e) {
            logger.error("Error getting test data for locale {} and key {}: {}", locale, key, e.getMessage());
        }
        
        logger.warn("Test data not found for locale {} and key {}", locale, key);
        return "";
    }

    /**
     * Get all available locales
     */
    public static String[] getAvailableLocales() {
        try {
            JsonNode localesNode = localesConfig.get("locales");
            return localesNode.fieldNames().next() != null ? 
                   StreamSupport.stream(
                       Spliterators.spliteratorUnknownSize(localesNode.fieldNames(), Spliterator.ORDERED), 
                       false).toArray(String[]::new) : new String[0];
        } catch (Exception e) {
            logger.error("Error getting available locales: {}", e.getMessage());
            return new String[]{"US"};
        }
    }

    /**
     * Get all available browsers
     */
    public static String[] getAvailableBrowsers() {
        try {
            JsonNode browsersNode = browsersConfig.get("browsers");
            return browsersNode.fieldNames().next() != null ? 
                   StreamSupport.stream(
                       Spliterators.spliteratorUnknownSize(browsersNode.fieldNames(), Spliterator.ORDERED), 
                       false).toArray(String[]::new) : new String[0];
        } catch (Exception e) {
            logger.error("Error getting available browsers: {}", e.getMessage());
            return new String[]{"chrome"};
        }
    }

    /**
     * Validate if locale is supported
     */
    public static boolean isLocaleSupported(String locale) {
        try {
            return localesConfig.get("locales").has(locale.toUpperCase());
        } catch (Exception e) {
            logger.error("Error checking if locale {} is supported: {}", locale, e.getMessage());
            return false;
        }
    }

    /**
     * Validate if browser is supported
     */
    public static boolean isBrowserSupported(String browser) {
        try {
            return browsersConfig.get("browsers").has(browser.toLowerCase());
        } catch (Exception e) {
            logger.error("Error checking if browser {} is supported: {}", browser, e.getMessage());
            return false;
        }
    }
} 