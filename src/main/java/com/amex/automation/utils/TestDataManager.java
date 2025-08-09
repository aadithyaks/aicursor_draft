package com.amex.automation.utils;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import java.io.InputStream;
import java.util.*;
import java.util.concurrent.ConcurrentHashMap;

public class TestDataManager {
    private static final Logger logger = LogManager.getLogger(TestDataManager.class);
    private static final ObjectMapper objectMapper = new ObjectMapper();
    private static JsonNode commonTestData;
    private static JsonNode localeSpecificTestData;
    private static final Map<String, Object> testDataCache = new ConcurrentHashMap<>();
    
    static {
        loadTestData();
    }

    /**
     * Load test data from JSON files
     */
    private static void loadTestData() {
        try {
            // Load common test data
            InputStream commonStream = TestDataManager.class.getClassLoader()
                    .getResourceAsStream("testdata/common-testdata.json");
            if (commonStream != null) {
                commonTestData = objectMapper.readTree(commonStream);
                logger.info("Common test data loaded successfully");
            } else {
                logger.error("Common test data file not found");
            }

            // Load locale-specific test data
            InputStream localeStream = TestDataManager.class.getClassLoader()
                    .getResourceAsStream("testdata/locale-specific-testdata.json");
            if (localeStream != null) {
                localeSpecificTestData = objectMapper.readTree(localeStream);
                logger.info("Locale-specific test data loaded successfully");
            } else {
                logger.error("Locale-specific test data file not found");
            }

        } catch (Exception e) {
            logger.error("Error loading test data: {}", e.getMessage(), e);
        }
    }

    /**
     * Get common test data by path
     */
    public static String getCommonTestData(String path) {
        try {
            String[] pathParts = path.split("\\.");
            JsonNode current = commonTestData;
            
            for (String part : pathParts) {
                current = current.get(part);
                if (current == null) {
                    logger.warn("Test data path not found: {}", path);
                    return null;
                }
            }
            
            String value = current.asText();
            logger.debug("Retrieved common test data for path {}: {}", path, value);
            return value;
            
        } catch (Exception e) {
            logger.error("Error retrieving common test data for path {}: {}", path, e.getMessage());
            return null;
        }
    }

    /**
     * Get locale-specific test data
     */
    public static String getLocaleTestData(String locale, String path) {
        try {
            String cacheKey = locale + "." + path;
            if (testDataCache.containsKey(cacheKey)) {
                return (String) testDataCache.get(cacheKey);
            }

            String[] pathParts = path.split("\\.");
            JsonNode current = localeSpecificTestData.get(locale.toUpperCase());
            
            if (current == null) {
                logger.warn("Locale not found in test data: {}", locale);
                return null;
            }
            
            for (String part : pathParts) {
                current = current.get(part);
                if (current == null) {
                    logger.warn("Test data path not found for locale {}: {}", locale, path);
                    return null;
                }
            }
            
            String value = current.asText();
            testDataCache.put(cacheKey, value);
            logger.debug("Retrieved locale test data for {} - {}: {}", locale, path, value);
            return value;
            
        } catch (Exception e) {
            logger.error("Error retrieving locale test data for {} - {}: {}", locale, path, e.getMessage());
            return null;
        }
    }

    /**
     * Get user data for specific locale
     */
    public static Map<String, String> getUserData(String locale, String userType) {
        Map<String, String> userData = new HashMap<>();
        try {
            JsonNode userNode = localeSpecificTestData.get(locale.toUpperCase())
                    .get("users").get(userType);
            
            if (userNode != null) {
                userNode.fields().forEachRemaining(entry -> 
                    userData.put(entry.getKey(), entry.getValue().asText()));
                logger.debug("Retrieved user data for locale {} - {}: {}", locale, userType, userData.size());
            }
        } catch (Exception e) {
            logger.error("Error retrieving user data for {} - {}: {}", locale, userType, e.getMessage());
        }
        return userData;
    }

    /**
     * Get address data for specific locale
     */
    public static Map<String, String> getAddressData(String locale, String addressType) {
        Map<String, String> addressData = new HashMap<>();
        try {
            JsonNode addressNode = localeSpecificTestData.get(locale.toUpperCase())
                    .get("addresses").get(addressType);
            
            if (addressNode != null) {
                addressNode.fields().forEachRemaining(entry -> 
                    addressData.put(entry.getKey(), entry.getValue().asText()));
                logger.debug("Retrieved address data for locale {} - {}: {}", locale, addressType, addressData.size());
            }
        } catch (Exception e) {
            logger.error("Error retrieving address data for {} - {}: {}", locale, addressType, e.getMessage());
        }
        return addressData;
    }

    /**
     * Get credit card test data
     */
    public static Map<String, String> getCreditCardData(String cardType, boolean valid) {
        Map<String, String> cardData = new HashMap<>();
        try {
            String dataPath = valid ? "validTestCards" : "invalidTestCards";
            JsonNode cardNode = commonTestData.get("creditCards").get(dataPath).get(cardType);
            
            if (cardNode != null) {
                cardNode.fields().forEachRemaining(entry -> 
                    cardData.put(entry.getKey(), entry.getValue().asText()));
                logger.debug("Retrieved credit card data for {}: {}", cardType, cardData.size());
            }
        } catch (Exception e) {
            logger.error("Error retrieving credit card data for {}: {}", cardType, e.getMessage());
        }
        return cardData;
    }

    /**
     * Get search terms for specific locale
     */
    public static List<String> getSearchTerms(String locale) {
        List<String> searchTerms = new ArrayList<>();
        try {
            JsonNode searchNode = localeSpecificTestData.get(locale.toUpperCase()).get("searchTerms");
            
            if (searchNode != null && searchNode.isArray()) {
                searchNode.forEach(term -> searchTerms.add(term.asText()));
                logger.debug("Retrieved {} search terms for locale {}", searchTerms.size(), locale);
            }
        } catch (Exception e) {
            logger.error("Error retrieving search terms for locale {}: {}", locale, e.getMessage());
        }
        return searchTerms;
    }

    /**
     * Get common search terms by category
     */
    public static List<String> getCommonSearchTerms(String category) {
        List<String> searchTerms = new ArrayList<>();
        try {
            JsonNode searchNode = commonTestData.get("searchTerms").get(category);
            
            if (searchNode != null && searchNode.isArray()) {
                searchNode.forEach(term -> searchTerms.add(term.asText()));
                logger.debug("Retrieved {} search terms for category {}", searchTerms.size(), category);
            }
        } catch (Exception e) {
            logger.error("Error retrieving search terms for category {}: {}", category, e.getMessage());
        }
        return searchTerms;
    }

    /**
     * Get navigation menu items
     */
    public static List<String> getNavigationItems(String menuType) {
        List<String> menuItems = new ArrayList<>();
        try {
            JsonNode menuNode = commonTestData.get("navigation").get(menuType);
            
            if (menuNode != null && menuNode.isArray()) {
                menuNode.forEach(item -> menuItems.add(item.asText()));
                logger.debug("Retrieved {} navigation items for {}", menuItems.size(), menuType);
            }
        } catch (Exception e) {
            logger.error("Error retrieving navigation items for {}: {}", menuType, e.getMessage());
        }
        return menuItems;
    }

    /**
     * Get form data for testing
     */
    public static Map<String, String> getFormData(String formType, boolean valid) {
        Map<String, String> formData = new HashMap<>();
        try {
            String dataPath = valid ? "validData" : "invalidData";
            JsonNode formNode = commonTestData.get("forms").get(formType).get(dataPath);
            
            if (formNode != null) {
                formNode.fields().forEachRemaining(entry -> 
                    formData.put(entry.getKey(), entry.getValue().asText()));
                logger.debug("Retrieved form data for {} - {}: {}", formType, dataPath, formData.size());
            }
        } catch (Exception e) {
            logger.error("Error retrieving form data for {} - {}: {}", formType, valid, e.getMessage());
        }
        return formData;
    }

    /**
     * Get validation messages
     */
    public static String getValidationMessage(String messageType, String messageKey) {
        try {
            JsonNode messageNode = commonTestData.get("validation").get(messageType).get(messageKey);
            if (messageNode != null) {
                String message = messageNode.asText();
                logger.debug("Retrieved validation message for {} - {}: {}", messageType, messageKey, message);
                return message;
            }
        } catch (Exception e) {
            logger.error("Error retrieving validation message for {} - {}: {}", messageType, messageKey, e.getMessage());
        }
        return null;
    }

    /**
     * Get timeout values
     */
    public static int getTimeout(String timeoutType) {
        try {
            JsonNode timeoutNode = commonTestData.get("timeouts").get(timeoutType);
            if (timeoutNode != null) {
                int timeout = timeoutNode.asInt();
                logger.debug("Retrieved timeout for {}: {}", timeoutType, timeout);
                return timeout;
            }
        } catch (Exception e) {
            logger.error("Error retrieving timeout for {}: {}", timeoutType, e.getMessage());
        }
        return 30; // Default timeout
    }

    /**
     * Get currency information for locale
     */
    public static String getCurrency(String locale) {
        return getLocaleTestData(locale, "currency");
    }

    /**
     * Get currency symbol for locale
     */
    public static String getCurrencySymbol(String locale) {
        return getLocaleTestData(locale, "currencySymbol");
    }

    /**
     * Get phone format for locale
     */
    public static String getPhoneFormat(String locale) {
        return getLocaleTestData(locale, "phoneFormat");
    }

    /**
     * Get date format for locale
     */
    public static String getDateFormat(String locale) {
        return getLocaleTestData(locale, "dateFormat");
    }

    /**
     * Validate data against locale-specific rules
     */
    public static boolean validateData(String locale, String dataType, String value) {
        try {
            String pattern = getLocaleTestData(locale, "validationRules." + dataType);
            if (pattern != null && value != null) {
                boolean isValid = value.matches(pattern);
                logger.debug("Validation for {} - {} - {}: {}", locale, dataType, value, isValid);
                return isValid;
            }
        } catch (Exception e) {
            logger.error("Error validating data for {} - {} - {}: {}", locale, dataType, value, e.getMessage());
        }
        return false;
    }

    /**
     * Generate random test data based on locale
     */
    public static String generateRandomData(String locale, String dataType) {
        Random random = new Random();
        
        switch (dataType.toLowerCase()) {
            case "email":
                return "test" + random.nextInt(10000) + "@testmail.com";
            case "phone":
                return generateRandomPhone(locale);
            case "firstname":
                return "Test" + random.nextInt(1000);
            case "lastname":
                return "User" + random.nextInt(1000);
            default:
                return "TestData" + random.nextInt(10000);
        }
    }

    /**
     * Generate random phone number based on locale format
     */
    private static String generateRandomPhone(String locale) {
        Random random = new Random();
        String format = getPhoneFormat(locale);
        
        if (format != null) {
            // Simple implementation - replace X with random digits
            StringBuilder phone = new StringBuilder(format);
            for (int i = 0; i < phone.length(); i++) {
                if (phone.charAt(i) == 'X') {
                    phone.setCharAt(i, (char) ('0' + random.nextInt(10)));
                }
            }
            return phone.toString();
        }
        
        return "+1-555-" + String.format("%04d", random.nextInt(10000));
    }

    /**
     * Get all available locales from test data
     */
    public static Set<String> getAvailableLocales() {
        Set<String> locales = new HashSet<>();
        try {
            if (localeSpecificTestData != null) {
                localeSpecificTestData.fieldNames().forEachRemaining(locales::add);
                logger.debug("Retrieved {} available locales", locales.size());
            }
        } catch (Exception e) {
            logger.error("Error retrieving available locales: {}", e.getMessage());
        }
        return locales;
    }

    /**
     * Clear test data cache
     */
    public static void clearCache() {
        testDataCache.clear();
        logger.debug("Test data cache cleared");
    }

    /**
     * Reload test data from files
     */
    public static void reloadTestData() {
        clearCache();
        loadTestData();
        logger.info("Test data reloaded");
    }

    /**
     * Get random element from a list
     */
    public static <T> T getRandomElement(List<T> list) {
        if (list == null || list.isEmpty()) {
            return null;
        }
        Random random = new Random();
        return list.get(random.nextInt(list.size()));
    }

    /**
     * Get test data as JSON node for complex operations
     */
    public static JsonNode getTestDataNode(String locale, String path) {
        try {
            String[] pathParts = path.split("\\.");
            JsonNode current = localeSpecificTestData.get(locale.toUpperCase());
            
            for (String part : pathParts) {
                current = current.get(part);
                if (current == null) {
                    return null;
                }
            }
            
            return current;
        } catch (Exception e) {
            logger.error("Error retrieving test data node for {} - {}: {}", locale, path, e.getMessage());
            return null;
        }
    }
} 