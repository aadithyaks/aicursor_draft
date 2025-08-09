# 📊 Test Data Management System

## Overview

The Test Data Management System provides a comprehensive, scalable solution for managing test data across multiple locales and test scenarios. It supports JSON-based configuration, data providers for TestNG, and intelligent caching for optimal performance.

## 🏗️ Architecture

### Components

1. **TestDataManager**: Core utility class for data retrieval and management
2. **JSON Data Files**: Structured test data storage
3. **TestNG Data Providers**: Parameterized test data supply
4. **Caching System**: Performance optimization for data access
5. **Validation Framework**: Locale-specific data validation

### Data Storage Structure

```
src/test/resources/testdata/
├── common-testdata.json          # Shared test data across all locales
└── locale-specific-testdata.json # Locale-specific configurations
```

## 📋 Data Categories

### Common Test Data (`common-testdata.json`)

| Category | Description | Examples |
|----------|-------------|----------|
| **Users** | Generic user profiles | Test users with different characteristics |
| **Credit Cards** | Valid/Invalid card data | Visa, MasterCard, AmEx test numbers |
| **Addresses** | Generic address templates | US, UK, international addresses |
| **Search Terms** | Common search keywords | Product categories, services |
| **Navigation** | Menu and footer items | Main navigation, footer links |
| **Forms** | Form data templates | Contact forms, application forms |
| **Validation** | Error/Success messages | Field validation messages |
| **Timeouts** | Wait time configurations | Page load, element visibility |
| **URLs** | Environment endpoints | Base URLs, API endpoints |

### Locale-Specific Data (`locale-specific-testdata.json`)

| Category | Description | Locale-Specific Elements |
|----------|-------------|--------------------------|
| **Currency** | Currency codes and symbols | USD, GBP, EUR, JPY, etc. |
| **Phone Formats** | Country-specific patterns | +1-XXX-XXX-XXXX, +44-XX-XXXX-XXXX |
| **Postal Codes** | Regional code formats | ZIP, Postcode, PLZ, 郵便番号 |
| **Date Formats** | Cultural date patterns | MM/DD/YYYY, DD/MM/YYYY, YYYY/MM/DD |
| **Users** | Locale-appropriate profiles | Names, IDs, income in local currency |
| **Addresses** | Country-specific formats | State vs Province, ZIP vs Postcode |
| **Search Terms** | Localized keywords | Language-specific product terms |
| **Validation Rules** | Regional patterns | SSN, NI Number, SIN, PAN, etc. |

## 🔧 Usage Examples

### Basic Data Retrieval

```java
// Get common test data
String errorMessage = TestDataManager.getCommonTestData("validation.errorMessages.requiredField");

// Get locale-specific data
String currency = TestDataManager.getLocaleTestData("US", "currency");
String phoneFormat = TestDataManager.getPhoneFormat("UK");
```

### User Data Management

```java
// Get complete user profile for locale
Map<String, String> userData = TestDataManager.getUserData("GERMANY", "standardUser");
String firstName = userData.get("firstName");  // "Klaus"
String email = userData.get("email");          // "klaus.mueller@detestemail.de"

// Get address data
Map<String, String> address = TestDataManager.getAddressData("JAPAN", "residential");
String postalCode = address.get("postalCode"); // "160-0023"
```

### Credit Card Testing

```java
// Get valid credit card data
Map<String, String> visaCard = TestDataManager.getCreditCardData("visa", true);
String cardNumber = visaCard.get("number");    // "4111111111111111"
String cvv = visaCard.get("cvv");              // "123"

// Get invalid card for negative testing
Map<String, String> invalidCard = TestDataManager.getCreditCardData("expiredCard", false);
```

### Data Validation

```java
// Validate locale-specific formats
boolean isValidZip = TestDataManager.validateData("US", "zipCode", "12345");       // true
boolean isValidUKPost = TestDataManager.validateData("UK", "postcode", "SW1A 1AA"); // true
boolean isValidGermanPost = TestDataManager.validateData("GERMANY", "postalCode", "12345"); // true
```

### Random Data Generation

```java
// Generate random data by type and locale
String randomEmail = TestDataManager.generateRandomData("US", "email");
String randomPhone = TestDataManager.generateRandomData("FRANCE", "phone");
String randomName = TestDataManager.generateRandomData("JAPAN", "firstname");
```

## 🧪 TestNG Data Providers

### Available Data Providers

| Provider Name | Description | Parameters | Use Case |
|---------------|-------------|------------|----------|
| `allLocales` | All supported locales | (String locale) | Locale coverage testing |
| `localeBrowserCombinations` | All locale-browser pairs | (String locale, String browser) | Cross-browser testing |
| `searchTermsByLocale` | Locale-specific search terms | (String locale, String term) | Search functionality |
| `userDataByLocale` | User profiles by locale | (String locale, Map userData) | Form filling tests |
| `addressDataByLocale` | Address data by locale | (String locale, String type, Map address) | Address validation |
| `creditCardData` | Credit card test data | (String cardType, boolean valid) | Payment testing |
| `validationRulesData` | Validation test cases | (String locale, String type, String value, boolean expected) | Input validation |
| `currencyByLocale` | Currency information | (String locale, String currency, String symbol) | Currency display |

### Data Provider Usage

```java
@Test(dataProvider = "allLocales", dataProviderClass = TestDataProviders.class)
public void testCurrencyDisplay(String locale) {
    String currency = TestDataManager.getCurrency(locale);
    String symbol = TestDataManager.getCurrencySymbol(locale);
    // Test currency display for locale
}

@Test(dataProvider = "userDataByLocale", dataProviderClass = TestDataProviders.class)
public void testUserRegistration(String locale, Map<String, String> userData) {
    // Use userData to fill registration form
    // Validate locale-specific requirements
}

@Test(dataProvider = "validationRulesData", dataProviderClass = TestDataProviders.class)
public void testInputValidation(String locale, String dataType, String value, boolean expectedValid) {
    boolean actualValid = validateInput(locale, dataType, value);
    assertThat(actualValid).isEqualTo(expectedValid);
}
```

## 🚀 Advanced Features

### Caching System

```java
// Automatic caching for performance
String currency1 = TestDataManager.getLocaleTestData("US", "currency"); // Loads from file
String currency2 = TestDataManager.getLocaleTestData("US", "currency"); // Returns from cache

// Manual cache management
TestDataManager.clearCache();        // Clear all cached data
TestDataManager.reloadTestData();    // Reload data from files
```

### Dynamic Data Generation

```java
// Generate data based on locale patterns
String germanPhone = TestDataManager.generateRandomData("GERMANY", "phone");
// Result: "+49-30-12345678" (follows German format)

String japaneseEmail = TestDataManager.generateRandomData("JAPAN", "email");
// Result: "test1234@testmail.com"
```

### Data Validation Framework

```java
// Built-in validation rules for each locale
boolean validUSPhone = TestDataManager.validateData("US", "phone", "+1-555-123-4567");
boolean validUKPostcode = TestDataManager.validateData("UK", "postcode", "SW1A 1AA");
boolean validGermanTaxId = TestDataManager.validateData("GERMANY", "steuerNummer", "123/456/78901");
```

## 📝 Adding New Test Data

### Adding a New Locale

1. **Update `locale-specific-testdata.json`**:
```json
{
  "SPAIN": {
    "currency": "EUR",
    "currencySymbol": "€",
    "phoneFormat": "+34-XXX-XXX-XXX",
    "users": {
      "standardUser": {
        "firstName": "Carlos",
        "lastName": "García",
        "email": "carlos.garcia@sptestemail.es"
      }
    }
  }
}
```

2. **Update data providers** to include the new locale
3. **Add validation rules** for the new locale
4. **Update TestNG suites** to include the new locale

### Adding New Data Categories

1. **Add to JSON structure**:
```json
{
  "newCategory": {
    "property1": "value1",
    "property2": "value2"
  }
}
```

2. **Add retrieval method** in `TestDataManager`:
```java
public static String getNewCategoryData(String key) {
    return getCommonTestData("newCategory." + key);
}
```

3. **Create data provider** if needed:
```java
@DataProvider(name = "newCategoryData")
public static Object[][] getNewCategoryData() {
    // Return test data combinations
}
```

## ⚡ Performance Optimization

### Caching Strategy

- **Automatic caching** for frequently accessed data
- **Thread-safe** concurrent access with `ConcurrentHashMap`
- **Memory efficient** with selective caching
- **Cache invalidation** when data is reloaded

### Best Practices

1. **Batch data retrieval** for related test data
2. **Use appropriate data providers** for parallel execution
3. **Cache frequently used data** in test setup
4. **Reload data only when necessary**

```java
// Efficient: Batch retrieval
Map<String, String> userData = TestDataManager.getUserData("US", "standardUser");
String firstName = userData.get("firstName");
String lastName = userData.get("lastName");
String email = userData.get("email");

// Less efficient: Individual calls
String firstName = TestDataManager.getLocaleTestData("US", "users.standardUser.firstName");
String lastName = TestDataManager.getLocaleTestData("US", "users.standardUser.lastName");
String email = TestDataManager.getLocaleTestData("US", "users.standardUser.email");
```

## 🧪 Testing the System

### Data-Driven Test Suite

Run comprehensive data validation tests:

```bash
# Run data-driven test suite
./run-tests.sh --suite data-driven-tests

# Run specific data provider tests
mvn test -Dtest=DataDrivenTests#testValidationRules
```

### Validation Coverage

The test suite validates:
- ✅ Data structure integrity
- ✅ Locale-specific formatting
- ✅ Validation rule accuracy
- ✅ Cache functionality
- ✅ Random data generation
- ✅ Data provider functionality

## 📊 Data Coverage Matrix

| Locale | Currency | Phone | Postal | Address | User | Search | Validation |
|--------|----------|-------|---------|---------|------|--------|------------|
| US | ✅ USD | ✅ +1 | ✅ ZIP | ✅ State | ✅ SSN | ✅ EN | ✅ Regex |
| UK | ✅ GBP | ✅ +44 | ✅ Postcode | ✅ County | ✅ NI | ✅ EN | ✅ Regex |
| CANADA | ✅ CAD | ✅ +1 | ✅ Postal | ✅ Province | ✅ SIN | ✅ EN | ✅ Regex |
| GERMANY | ✅ EUR | ✅ +49 | ✅ PLZ | ✅ Stadt | ✅ Steuer | ✅ DE | ✅ Regex |
| FRANCE | ✅ EUR | ✅ +33 | ✅ Code | ✅ Ville | ✅ NIR | ✅ FR | ✅ Regex |
| JAPAN | ✅ JPY | ✅ +81 | ✅ 郵便 | ✅ 住所 | ✅ My# | ✅ JP | ✅ Regex |
| AUSTRALIA | ✅ AUD | ✅ +61 | ✅ Postcode | ✅ State | ✅ TFN | ✅ EN | ✅ Regex |
| INDIA | ✅ INR | ✅ +91 | ✅ PIN | ✅ State | ✅ PAN | ✅ EN | ✅ Regex |

## 🔮 Future Enhancements

### Planned Features

1. **Database Integration**: Support for external data sources
2. **Excel/CSV Support**: Import test data from spreadsheets  
3. **API Data Generation**: Dynamic data from external APIs
4. **Data Versioning**: Track changes in test data over time
5. **Enhanced Validation**: More complex validation rules
6. **Data Encryption**: Secure sensitive test data
7. **Real-time Updates**: Hot-reload data without test restart

### Extensibility

The system is designed for easy extension:
- **Pluggable data sources** (JSON, XML, Database, API)
- **Custom validation rules** for specific business requirements
- **Configurable caching strategies** for different data types
- **Locale-specific data transformations** for complex scenarios

## 📞 Support

For test data management questions:
1. Check existing data in JSON files
2. Review data provider implementations
3. Validate data format requirements
4. Consult locale-specific documentation 