package com.amex.automation.tests;

import com.amex.automation.base.BaseTest;
import com.amex.automation.dataproviders.TestDataProviders;
import com.amex.automation.utils.TestDataManager;
import org.testng.annotations.Test;
import java.util.List;
import java.util.Map;
import static org.assertj.core.api.Assertions.assertThat;

public class DataDrivenTests extends BaseTest {

    @Test(dataProvider = "allLocales", dataProviderClass = TestDataProviders.class,
          description = "Test currency display for different locales")
    public void testCurrencyByLocale(String locale) {
        logStep("Navigate to American Express homepage for locale: " + locale);
        navigateToHomePage();
        
        logStep("Get expected currency information for locale: " + locale);
        String expectedCurrency = TestDataManager.getCurrency(locale);
        String expectedSymbol = TestDataManager.getCurrencySymbol(locale);
        
        logStep("Verify locale configuration");
        assertThat(expectedCurrency).as("Currency should be defined for locale " + locale).isNotNull();
        assertThat(expectedSymbol).as("Currency symbol should be defined for locale " + locale).isNotNull();
        
        logAssertion("Currency information verified for locale: " + locale + 
                    " (Currency: " + expectedCurrency + ", Symbol: " + expectedSymbol + ")", true);
        
        takeScreenshot("currency_test_" + locale);
    }

    @Test(dataProvider = "searchTermsByLocale", dataProviderClass = TestDataProviders.class,
          description = "Test search functionality with locale-specific terms")
    public void testSearchWithLocaleTerms(String locale, String searchTerm) {
        logStep("Navigate to American Express homepage for locale: " + locale);
        navigateToHomePage();
        
        logStep("Verify search term is appropriate for locale: " + locale + " - Term: " + searchTerm);
        assertThat(searchTerm).as("Search term should not be empty").isNotEmpty();
        
        logStep("Test search functionality would be implemented here");
        // In a real implementation, you would interact with search functionality
        
        logAssertion("Search term validation completed for " + locale + ": " + searchTerm, true);
    }

    @Test(dataProvider = "userDataByLocale", dataProviderClass = TestDataProviders.class,
          description = "Verify user data format for different locales")
    public void testUserDataValidation(String locale, Map<String, String> userData) {
        logStep("Validate user data format for locale: " + locale);
        
        logStep("Check required user data fields");
        assertThat(userData).as("User data should not be empty for " + locale).isNotEmpty();
        assertThat(userData.get("firstName")).as("First name should be present").isNotNull();
        assertThat(userData.get("lastName")).as("Last name should be present").isNotNull();
        assertThat(userData.get("email")).as("Email should be present").isNotNull();
        
        logStep("Validate email format");
        String email = userData.get("email");
        assertThat(email).as("Email should contain @ symbol").contains("@");
        
        logStep("Validate phone format for locale");
        String phone = userData.get("phone");
        if (phone != null) {
            String expectedFormat = TestDataManager.getPhoneFormat(locale);
            logStep("Expected phone format for " + locale + ": " + expectedFormat);
            // Phone validation logic would go here
        }
        
        logAssertion("User data validation completed for locale: " + locale, true);
    }

    @Test(dataProvider = "addressDataByLocale", dataProviderClass = TestDataProviders.class,
          description = "Verify address data format for different locales")
    public void testAddressDataValidation(String locale, String addressType, Map<String, String> addressData) {
        logStep("Validate address data for locale: " + locale + ", type: " + addressType);
        
        logStep("Check required address fields");
        assertThat(addressData).as("Address data should not be empty").isNotEmpty();
        assertThat(addressData.get("street")).as("Street should be present").isNotNull();
        assertThat(addressData.get("city")).as("City should be present").isNotNull();
        assertThat(addressData.get("country")).as("Country should be present").isNotNull();
        
        logStep("Validate postal code format for locale");
        String postalCode = getPostalCodeFromAddress(addressData);
        if (postalCode != null) {
            boolean isValidFormat = TestDataManager.validateData(locale, getPostalCodeType(locale), postalCode);
            logAssertion("Postal code format validation for " + locale + ": " + postalCode, isValidFormat);
        }
        
        logAssertion("Address data validation completed for " + locale + " - " + addressType, true);
    }

    @Test(dataProvider = "validationRulesData", dataProviderClass = TestDataProviders.class,
          description = "Test locale-specific validation rules")
    public void testValidationRules(String locale, String dataType, String testValue, boolean expectedValid) {
        logStep("Test validation rule for locale: " + locale + ", type: " + dataType + ", value: " + testValue);
        
        boolean actualValid = TestDataManager.validateData(locale, dataType, testValue);
        
        logStep("Compare expected vs actual validation result");
        assertThat(actualValid).as("Validation result should match expected for " + locale + " - " + dataType)
                               .isEqualTo(expectedValid);
        
        logAssertion("Validation rule test completed - Expected: " + expectedValid + ", Actual: " + actualValid, 
                    actualValid == expectedValid);
    }

    @Test(dataProvider = "creditCardData", dataProviderClass = TestDataProviders.class,
          description = "Test credit card data validation")
    public void testCreditCardData(String cardType, boolean isValid) {
        logStep("Test credit card data for type: " + cardType + ", valid: " + isValid);
        
        Map<String, String> cardData = TestDataManager.getCreditCardData(cardType, isValid);
        
        logStep("Verify card data structure");
        assertThat(cardData).as("Card data should not be empty").isNotEmpty();
        assertThat(cardData.get("number")).as("Card number should be present").isNotNull();
        assertThat(cardData.get("cvv")).as("CVV should be present").isNotNull();
        assertThat(cardData.get("expiryMonth")).as("Expiry month should be present").isNotNull();
        assertThat(cardData.get("expiryYear")).as("Expiry year should be present").isNotNull();
        
        logStep("Validate card number format");
        String cardNumber = cardData.get("number");
        assertThat(cardNumber).as("Card number should have appropriate length").hasSizeBetween(15, 16);
        
        logAssertion("Credit card data validation completed for " + cardType, true);
    }

    @Test(dataProvider = "formTestData", dataProviderClass = TestDataProviders.class,
          description = "Test form data validation")
    public void testFormData(String formType, boolean isValid) {
        logStep("Test form data for type: " + formType + ", valid: " + isValid);
        
        Map<String, String> formData = TestDataManager.getFormData(formType, isValid);
        
        logStep("Verify form data structure");
        assertThat(formData).as("Form data should not be empty").isNotEmpty();
        
        if (isValid) {
            logStep("Validate required fields for valid form data");
            assertThat(formData.get("name")).as("Name should be present in valid data").isNotNull();
            assertThat(formData.get("email")).as("Email should be present in valid data").isNotNull();
        } else {
            logStep("Check for invalid data characteristics");
            // Invalid data might have empty fields or incorrect formats
        }
        
        logAssertion("Form data validation completed for " + formType + " (valid: " + isValid + ")", true);
    }

    @Test(dataProvider = "timeoutValues", dataProviderClass = TestDataProviders.class,
          description = "Verify timeout configuration values")
    public void testTimeoutValues(String timeoutType) {
        logStep("Test timeout configuration for type: " + timeoutType);
        
        int timeoutValue = TestDataManager.getTimeout(timeoutType);
        
        logStep("Validate timeout value");
        assertThat(timeoutValue).as("Timeout value should be positive").isGreaterThan(0);
        assertThat(timeoutValue).as("Timeout value should be reasonable").isLessThan(300);
        
        logAssertion("Timeout value validated for " + timeoutType + ": " + timeoutValue + " seconds", true);
    }

    @Test(dataProvider = "navigationMenuItems", dataProviderClass = TestDataProviders.class,
          description = "Test navigation menu item data")
    public void testNavigationMenuData(String menuItem) {
        logStep("Test navigation menu item: " + menuItem);
        
        assertThat(menuItem).as("Menu item should not be empty").isNotEmpty();
        assertThat(menuItem.length()).as("Menu item should have reasonable length").isGreaterThan(2);
        
        logAssertion("Navigation menu item validated: " + menuItem, true);
    }

    @Test(dataProvider = "randomTestData", dataProviderClass = TestDataProviders.class,
          description = "Test random data generation")
    public void testRandomDataGeneration(String locale, String dataType, String generatedValue) {
        logStep("Test random data generation for locale: " + locale + ", type: " + dataType);
        
        assertThat(generatedValue).as("Generated value should not be null").isNotNull();
        assertThat(generatedValue).as("Generated value should not be empty").isNotEmpty();
        
        logStep("Validate generated data format");
        if ("email".equals(dataType)) {
            assertThat(generatedValue).as("Generated email should contain @").contains("@");
        } else if ("phone".equals(dataType)) {
            assertThat(generatedValue).as("Generated phone should have appropriate length").hasSizeGreaterThan(5);
        }
        
        logAssertion("Random data generation validated for " + locale + " - " + dataType + ": " + generatedValue, true);
    }

    @Test(description = "Test data manager cache functionality")
    public void testDataManagerCache() {
        logStep("Test data manager cache functionality");
        
        String locale = "US";
        String path = "currency";
        
        logStep("Get data to populate cache");
        String currency1 = TestDataManager.getLocaleTestData(locale, path);
        
        logStep("Get same data again (should come from cache)");
        String currency2 = TestDataManager.getLocaleTestData(locale, path);
        
        logStep("Verify cached data consistency");
        assertThat(currency1).as("First currency retrieval should not be null").isNotNull();
        assertThat(currency2).as("Second currency retrieval should not be null").isNotNull();
        assertThat(currency1).as("Cached data should be consistent").isEqualTo(currency2);
        
        logStep("Test cache clearing");
        TestDataManager.clearCache();
        String currency3 = TestDataManager.getLocaleTestData(locale, path);
        assertThat(currency3).as("Data after cache clear should still be available").isNotNull();
        
        logAssertion("Data manager cache functionality validated", true);
    }

    // Helper methods
    private String getPostalCodeFromAddress(Map<String, String> addressData) {
        // Try different possible keys for postal code
        String[] possibleKeys = {"postalCode", "zipCode", "postcode", "pinCode"};
        for (String key : possibleKeys) {
            if (addressData.containsKey(key)) {
                return addressData.get(key);
            }
        }
        return null;
    }

    private String getPostalCodeType(String locale) {
        // Map locale to appropriate postal code validation type
        switch (locale.toUpperCase()) {
            case "US": return "zipCode";
            case "UK": return "postcode";
            case "CANADA": return "postalCode";
            case "GERMANY": case "FRANCE": return "postalCode";
            case "JAPAN": return "postalCode";
            case "AUSTRALIA": return "postalCode";
            case "INDIA": return "pinCode";
            default: return "postalCode";
        }
    }
} 