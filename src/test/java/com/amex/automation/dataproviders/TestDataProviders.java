package com.amex.automation.dataproviders;

import com.amex.automation.utils.TestDataManager;
import com.amex.automation.utils.ConfigurationManager;
import org.testng.annotations.DataProvider;
import java.util.*;

public class TestDataProviders {

    /**
     * Data provider for locale and browser combinations
     */
    @DataProvider(name = "localeBrowserCombinations", parallel = true)
    public static Object[][] getLocaleBrowserCombinations() {
        List<String> locales = Arrays.asList("US", "UK", "CANADA", "AUSTRALIA", "GERMANY", "FRANCE", "JAPAN", "INDIA");
        List<String> browsers = Arrays.asList("chrome", "firefox");
        
        List<Object[]> combinations = new ArrayList<>();
        for (String locale : locales) {
            for (String browser : browsers) {
                combinations.add(new Object[]{locale, browser});
            }
        }
        
        return combinations.toArray(new Object[0][]);
    }

    /**
     * Data provider for all supported locales
     */
    @DataProvider(name = "allLocales", parallel = true)
    public static Object[][] getAllLocales() {
        return new Object[][] {
            {"US"}, {"UK"}, {"CANADA"}, {"AUSTRALIA"}, 
            {"GERMANY"}, {"FRANCE"}, {"JAPAN"}, {"INDIA"}
        };
    }

    /**
     * Data provider for English-speaking locales only
     */
    @DataProvider(name = "englishLocales", parallel = true)
    public static Object[][] getEnglishLocales() {
        return new Object[][] {
            {"US"}, {"UK"}, {"CANADA"}, {"AUSTRALIA"}, {"INDIA"}
        };
    }

    /**
     * Data provider for European locales
     */
    @DataProvider(name = "europeanLocales", parallel = true)
    public static Object[][] getEuropeanLocales() {
        return new Object[][] {
            {"UK"}, {"GERMANY"}, {"FRANCE"}
        };
    }

    /**
     * Data provider for search terms by locale
     */
    @DataProvider(name = "searchTermsByLocale")
    public static Object[][] getSearchTermsByLocale() {
        List<Object[]> searchData = new ArrayList<>();
        List<String> locales = Arrays.asList("US", "UK", "GERMANY", "JAPAN");
        
        for (String locale : locales) {
            List<String> searchTerms = TestDataManager.getSearchTerms(locale);
            for (String term : searchTerms) {
                searchData.add(new Object[]{locale, term});
            }
        }
        
        return searchData.toArray(new Object[0][]);
    }

    /**
     * Data provider for user data by locale
     */
    @DataProvider(name = "userDataByLocale")
    public static Object[][] getUserDataByLocale() {
        List<Object[]> userData = new ArrayList<>();
        List<String> locales = Arrays.asList("US", "UK", "CANADA", "GERMANY", "FRANCE", "JAPAN", "AUSTRALIA", "INDIA");
        
        for (String locale : locales) {
            Map<String, String> user = TestDataManager.getUserData(locale, "standardUser");
            if (!user.isEmpty()) {
                userData.add(new Object[]{locale, user});
            }
        }
        
        return userData.toArray(new Object[0][]);
    }

    /**
     * Data provider for address data by locale
     */
    @DataProvider(name = "addressDataByLocale")
    public static Object[][] getAddressDataByLocale() {
        List<Object[]> addressData = new ArrayList<>();
        List<String> locales = Arrays.asList("US", "UK", "CANADA", "GERMANY", "FRANCE", "JAPAN", "AUSTRALIA", "INDIA");
        List<String> addressTypes = Arrays.asList("residential", "business");
        
        for (String locale : locales) {
            for (String addressType : addressTypes) {
                Map<String, String> address = TestDataManager.getAddressData(locale, addressType);
                if (!address.isEmpty()) {
                    addressData.add(new Object[]{locale, addressType, address});
                }
            }
        }
        
        return addressData.toArray(new Object[0][]);
    }

    /**
     * Data provider for credit card test data
     */
    @DataProvider(name = "creditCardData")
    public static Object[][] getCreditCardData() {
        return new Object[][] {
            {"visa", true},
            {"mastercard", true},
            {"amex", true},
            {"invalidNumber", false},
            {"expiredCard", false}
        };
    }

    /**
     * Data provider for valid credit cards only
     */
    @DataProvider(name = "validCreditCards")
    public static Object[][] getValidCreditCards() {
        return new Object[][] {
            {"visa"},
            {"mastercard"},
            {"amex"}
        };
    }

    /**
     * Data provider for invalid credit cards only
     */
    @DataProvider(name = "invalidCreditCards")
    public static Object[][] getInvalidCreditCards() {
        return new Object[][] {
            {"invalidNumber"},
            {"expiredCard"}
        };
    }

    /**
     * Data provider for form data testing
     */
    @DataProvider(name = "formTestData")
    public static Object[][] getFormTestData() {
        return new Object[][] {
            {"contactForm", true},
            {"contactForm", false}
        };
    }

    /**
     * Data provider for navigation menu items
     */
    @DataProvider(name = "navigationMenuItems")
    public static Object[][] getNavigationMenuItems() {
        List<String> menuItems = TestDataManager.getNavigationItems("mainMenuItems");
        List<Object[]> data = new ArrayList<>();
        
        for (String item : menuItems) {
            data.add(new Object[]{item});
        }
        
        return data.toArray(new Object[0][]);
    }

    /**
     * Data provider for footer link items
     */
    @DataProvider(name = "footerLinkItems")
    public static Object[][] getFooterLinkItems() {
        List<String> footerItems = TestDataManager.getNavigationItems("footerLinks");
        List<Object[]> data = new ArrayList<>();
        
        for (String item : footerItems) {
            data.add(new Object[]{item});
        }
        
        return data.toArray(new Object[0][]);
    }

    /**
     * Data provider for common search terms by category
     */
    @DataProvider(name = "searchTermsByCategory")
    public static Object[][] getSearchTermsByCategory() {
        List<Object[]> searchData = new ArrayList<>();
        List<String> categories = Arrays.asList("products", "services", "general");
        
        for (String category : categories) {
            List<String> terms = TestDataManager.getCommonSearchTerms(category);
            for (String term : terms) {
                searchData.add(new Object[]{category, term});
            }
        }
        
        return searchData.toArray(new Object[0][]);
    }

    /**
     * Data provider for currency validation by locale
     */
    @DataProvider(name = "currencyByLocale")
    public static Object[][] getCurrencyByLocale() {
        List<Object[]> currencyData = new ArrayList<>();
        List<String> locales = Arrays.asList("US", "UK", "CANADA", "GERMANY", "FRANCE", "JAPAN", "AUSTRALIA", "INDIA");
        
        for (String locale : locales) {
            String currency = TestDataManager.getCurrency(locale);
            String symbol = TestDataManager.getCurrencySymbol(locale);
            if (currency != null && symbol != null) {
                currencyData.add(new Object[]{locale, currency, symbol});
            }
        }
        
        return currencyData.toArray(new Object[0][]);
    }

    /**
     * Data provider for phone format validation by locale
     */
    @DataProvider(name = "phoneFormatByLocale")
    public static Object[][] getPhoneFormatByLocale() {
        List<Object[]> phoneData = new ArrayList<>();
        List<String> locales = Arrays.asList("US", "UK", "CANADA", "GERMANY", "FRANCE", "JAPAN", "AUSTRALIA", "INDIA");
        
        for (String locale : locales) {
            String phoneFormat = TestDataManager.getPhoneFormat(locale);
            if (phoneFormat != null) {
                phoneData.add(new Object[]{locale, phoneFormat});
            }
        }
        
        return phoneData.toArray(new Object[0][]);
    }

    /**
     * Data provider for random test data generation
     */
    @DataProvider(name = "randomTestData")
    public static Object[][] getRandomTestData() {
        List<Object[]> randomData = new ArrayList<>();
        List<String> locales = Arrays.asList("US", "UK", "GERMANY", "JAPAN");
        List<String> dataTypes = Arrays.asList("email", "phone", "firstname", "lastname");
        
        for (String locale : locales) {
            for (String dataType : dataTypes) {
                String randomValue = TestDataManager.generateRandomData(locale, dataType);
                randomData.add(new Object[]{locale, dataType, randomValue});
            }
        }
        
        return randomData.toArray(new Object[0][]);
    }

    /**
     * Data provider for validation rules testing
     */
    @DataProvider(name = "validationRulesData")
    public static Object[][] getValidationRulesData() {
        return new Object[][] {
            {"US", "zipCode", "12345", true},
            {"US", "zipCode", "12345-6789", true},
            {"US", "zipCode", "1234", false},
            {"US", "phone", "+1-555-123-4567", true},
            {"US", "phone", "555-123-4567", false},
            {"UK", "postcode", "SW1A 1AA", true},
            {"UK", "postcode", "12345", false},
            {"GERMANY", "postalCode", "12345", true},
            {"GERMANY", "postalCode", "1234", false},
            {"JAPAN", "postalCode", "123-4567", true},
            {"JAPAN", "postalCode", "1234567", false}
        };
    }

    /**
     * Data provider for timeout values
     */
    @DataProvider(name = "timeoutValues")
    public static Object[][] getTimeoutValues() {
        return new Object[][] {
            {"pageLoad"},
            {"elementVisible"},
            {"elementClickable"},
            {"ajaxRequest"}
        };
    }

    /**
     * Data provider for error messages
     */
    @DataProvider(name = "errorMessages")
    public static Object[][] getErrorMessages() {
        return new Object[][] {
            {"errorMessages", "requiredField"},
            {"errorMessages", "invalidEmail"},
            {"errorMessages", "invalidPhone"},
            {"errorMessages", "invalidZip"},
            {"errorMessages", "invalidSSN"}
        };
    }

    /**
     * Data provider for success messages
     */
    @DataProvider(name = "successMessages")
    public static Object[][] getSuccessMessages() {
        return new Object[][] {
            {"successMessages", "formSubmitted"},
            {"successMessages", "accountCreated"},
            {"successMessages", "applicationReceived"}
        };
    }

    /**
     * Data provider for locale-specific date formats
     */
    @DataProvider(name = "dateFormatByLocale")
    public static Object[][] getDateFormatByLocale() {
        List<Object[]> dateData = new ArrayList<>();
        List<String> locales = Arrays.asList("US", "UK", "CANADA", "GERMANY", "FRANCE", "JAPAN", "AUSTRALIA", "INDIA");
        
        for (String locale : locales) {
            String dateFormat = TestDataManager.getDateFormat(locale);
            if (dateFormat != null) {
                dateData.add(new Object[]{locale, dateFormat});
            }
        }
        
        return dateData.toArray(new Object[0][]);
    }

    /**
     * Data provider for browser-specific testing
     */
    @DataProvider(name = "allBrowsers")
    public static Object[][] getAllBrowsers() {
        return new Object[][] {
            {"chrome"},
            {"firefox"},
            {"edge"},
            {"chrome_headless"}
        };
    }

    /**
     * Data provider for cross-browser testing with priority locales
     */
    @DataProvider(name = "crossBrowserPriorityLocales")
    public static Object[][] getCrossBrowserPriorityLocales() {
        List<String> priorityLocales = Arrays.asList("US", "UK", "GERMANY");
        List<String> browsers = Arrays.asList("chrome", "firefox", "edge");
        
        List<Object[]> combinations = new ArrayList<>();
        for (String locale : priorityLocales) {
            for (String browser : browsers) {
                combinations.add(new Object[]{locale, browser});
            }
        }
        
        return combinations.toArray(new Object[0][]);
    }

    /**
     * Data provider for performance testing data
     */
    @DataProvider(name = "performanceTestData")
    public static Object[][] getPerformanceTestData() {
        return new Object[][] {
            {"US", "chrome", 30},
            {"UK", "chrome", 30},
            {"GERMANY", "firefox", 35},
            {"JAPAN", "chrome", 40}
        };
    }

    /**
     * Data provider for accessibility testing
     */
    @DataProvider(name = "accessibilityTestData")
    public static Object[][] getAccessibilityTestData() {
        List<String> locales = Arrays.asList("US", "UK", "GERMANY", "FRANCE");
        List<Object[]> data = new ArrayList<>();
        
        for (String locale : locales) {
            data.add(new Object[]{locale, "loginButton"});
            data.add(new Object[]{locale, "applyButton"});
            data.add(new Object[]{locale, "navigationMenu"});
            data.add(new Object[]{locale, "footerLinks"});
        }
        
        return data.toArray(new Object[0][]);
    }
} 