# American Express Multi-Locale Test Automation Framework

A comprehensive Selenium Java TestNG-based test automation framework designed to test the American Express website across multiple locales and cultures in parallel execution.

## 🚀 Features

- **Multi-Locale Support**: Test across 8 different locales (US, UK, Canada, Australia, Germany, France, Japan, India)
- **Cross-Browser Testing**: Support for Chrome, Firefox, Edge, and headless modes
- **Parallel Execution**: Run tests simultaneously across different browsers and locales
- **Page Object Model**: Clean, maintainable code structure using POM design pattern
- **Comprehensive Reporting**: ExtentReports with screenshots and detailed logging
- **Configuration Management**: JSON-based configuration for easy maintenance
- **Robust WebDriver Management**: Automatic driver setup and management
- **Screenshot Capture**: Automatic screenshot capture on test failures
- **Logging**: Comprehensive logging with Log4j2

## 📁 Project Structure

```
AI_Cursor_draft/
├── pom.xml                                 # Maven dependencies and configuration
├── run-tests.bat                          # Windows execution script
├── run-tests.sh                           # Unix/Linux execution script
├── README.md                              # Project documentation
│
├── src/main/java/com/amex/automation/
│   ├── driver/
│   │   └── DriverManager.java             # WebDriver management
│   ├── pages/
│   │   ├── BasePage.java                  # Base page object class
│   │   └── HomePage.java                  # Home page object class
│   └── utils/
│       ├── ConfigurationManager.java      # Configuration management
│       └── ExtentReportManager.java       # Reporting utilities
│
├── src/test/java/com/amex/automation/
│   ├── base/
│   │   ├── BaseTest.java                  # Base test class
│   │   └── ScreenshotUtils.java           # Screenshot utilities
│   └── tests/
│       ├── HomePageTests.java             # Homepage test scenarios
│       └── NavigationTests.java           # Navigation test scenarios
│
└── src/test/resources/
    ├── config/
    │   ├── locales.json                   # Locale configurations
    │   └── browsers.json                  # Browser configurations
    ├── testng-suites/
    │   ├── parallel-locale-tests.xml      # Full parallel test suite
    │   ├── smoke-tests.xml                # Quick smoke test suite
    │   └── cross-browser-tests.xml        # Cross-browser test suite
    └── log4j2.xml                         # Logging configuration
```

## 🛠️ Setup Instructions

### Prerequisites

1. **Java 11 or higher**
2. **Maven 3.6+**
3. **Chrome, Firefox, or Edge browser**
4. **Git** (for cloning the repository)

### Installation

1. **Clone the repository:**
   ```bash
   git clone <repository-url>
   cd AI_Cursor_draft
   ```

2. **Install dependencies:**
   ```bash
   mvn clean install
   ```

3. **Verify setup:**
   ```bash
   mvn test -Dtest=HomePageTests#testHomePageLoadsSuccessfully -Dbrowser=chrome -Dlocale=US
   ```

## 🚀 Running Tests

### Quick Start

#### Windows:
```cmd
run-tests.bat
```

#### Unix/Linux/Mac:
```bash
./run-tests.sh
```

### Command Line Options

Both scripts support the following options:

| Option | Description | Default | Available Values |
|--------|-------------|---------|------------------|
| `--suite` | Test suite to run | `parallel-locale-tests` | `parallel-locale-tests`, `smoke-tests`, `cross-browser-tests` |
| `--browser` | Browser to use | `chrome` | `chrome`, `firefox`, `edge`, `chrome_headless` |
| `--locale` | Locale to test | `US` | `US`, `UK`, `CANADA`, `AUSTRALIA`, `GERMANY`, `FRANCE`, `JAPAN`, `INDIA` |
| `--headless` | Run in headless mode | `false` | `true`, `false` |
| `--threads` | Number of parallel threads | `8` | Any positive integer |

### Example Commands

#### Run smoke tests:
```bash
./run-tests.sh --suite smoke-tests
```

#### Run cross-browser tests:
```bash
./run-tests.sh --suite cross-browser-tests --threads 4
```

#### Run specific locale in headless mode:
```bash
./run-tests.sh --locale GERMANY --headless true
```

#### Run with specific browser:
```bash
./run-tests.sh --browser firefox --locale UK
```

### Maven Commands

You can also run tests directly with Maven:

```bash
# Run all tests
mvn clean test

# Run specific test suite
mvn test -Dsuite=smoke-tests

# Run with specific parameters
mvn test -Dbrowser=chrome -Dlocale=US -Dheadless=false
```

## 📊 Test Suites

### 1. Parallel Locale Tests (`parallel-locale-tests.xml`)
- **Purpose**: Comprehensive testing across all locales
- **Execution**: 8 parallel threads
- **Coverage**: All test classes across multiple locales and browsers
- **Duration**: ~15-20 minutes

### 2. Smoke Tests (`smoke-tests.xml`)
- **Purpose**: Quick validation of core functionality
- **Execution**: 4 parallel threads
- **Coverage**: Critical test scenarios across key locales
- **Duration**: ~5-8 minutes

### 3. Cross-Browser Tests (`cross-browser-tests.xml`)
- **Purpose**: Browser compatibility validation
- **Execution**: 6 parallel threads
- **Coverage**: Same tests across different browsers
- **Duration**: ~10-15 minutes

## 🧪 Test Scenarios

### Homepage Tests
- ✅ Homepage loads successfully
- ✅ Page title verification
- ✅ Login button visibility
- ✅ Apply button visibility
- ✅ Hero section display
- ✅ Navigation links presence
- ✅ Featured products section
- ✅ Benefits section visibility
- ✅ Offers section visibility
- ✅ Social media links presence
- ✅ Country selector presence
- ✅ Locale-specific content verification
- ✅ Responsive design elements

### Navigation Tests
- ✅ Credit Cards navigation
- ✅ Business navigation
- ✅ Travel navigation
- ✅ Login button navigation
- ✅ Apply button navigation
- ✅ Navigation links accessibility
- ✅ Footer links accessibility
- ✅ Browser back functionality
- ✅ Page refresh maintains locale

## 🌍 Supported Locales

| Locale | URL | Language | Currency |
|--------|-----|----------|----------|
| US | https://www.americanexpress.com | en-US | USD |
| UK | https://www.americanexpress.com/uk | en-GB | GBP |
| Canada | https://www.americanexpress.com/ca/en | en-CA | CAD |
| Australia | https://www.americanexpress.com/au | en-AU | AUD |
| Germany | https://www.americanexpress.com/de | de-DE | EUR |
| France | https://www.americanexpress.com/fr | fr-FR | EUR |
| Japan | https://www.americanexpress.com/jp | ja-JP | JPY |
| India | https://www.americanexpress.com/in | en-IN | INR |

## 📈 Reports and Logs

### Generated Reports

1. **ExtentReports**
   - Location: `target/extent-reports/`
   - Format: HTML with screenshots
   - Features: Interactive dashboard, test categorization, system info

2. **TestNG Reports**
   - Location: `target/surefire-reports/`
   - Format: HTML and XML
   - Features: Test results summary, failure details

3. **Screenshots**
   - Location: `target/screenshots/`
   - Captured: On test failures and key verification points
   - Format: PNG with timestamps

4. **Logs**
   - Location: `target/logs/`
   - Files: `automation.log`, `test-execution.log`, `webdriver.log`
   - Format: Structured logging with timestamps

### Report Features

- **Test Execution Summary**: Pass/Fail counts, execution time
- **Locale-wise Results**: Results grouped by locale and browser
- **Screenshots**: Attached to relevant test steps
- **Error Details**: Stack traces and failure reasons
- **System Information**: Environment details, browser versions
- **Timeline**: Test execution timeline and duration

## ⚙️ Configuration

### Browser Configuration (`src/test/resources/config/browsers.json`)
```json
{
  "browsers": {
    "chrome": {
      "browserName": "chrome",
      "headless": false,
      "arguments": ["--disable-blink-features=AutomationControlled"]
    }
  }
}
```

### Locale Configuration (`src/test/resources/config/locales.json`)
```json
{
  "locales": {
    "US": {
      "url": "https://www.americanexpress.com",
      "language": "en-US",
      "expectedTitle": "Credit Cards, Rewards & Banking | American Express"
    }
  }
}
```

## 🔧 Customization

### Adding New Locales

1. Update `src/test/resources/config/locales.json`
2. Add new test configurations in TestNG XML files
3. Update `DriverManager.java` for language codes if needed

### Adding New Test Cases

1. Create new test methods in existing test classes or new test classes
2. Follow the existing pattern with `@Test` annotations
3. Use `logStep()` and `logAssertion()` for reporting
4. Add to appropriate TestNG XML suites

### Adding New Browsers

1. Update `src/test/resources/config/browsers.json`
2. Add browser configuration in `DriverManager.java`
3. Update execution scripts with new browser options

## 🚨 Troubleshooting

### Common Issues

1. **WebDriver not found**
   - Solution: WebDriverManager automatically downloads drivers
   - Check internet connectivity

2. **Tests failing due to timeouts**
   - Solution: Increase timeout values in `browsers.json`
   - Check network stability

3. **Locale-specific elements not found**
   - Solution: Update locators in page objects
   - Some elements may vary across locales

4. **Parallel execution issues**
   - Solution: Reduce thread count
   - Ensure sufficient system resources

### Debug Mode

Run tests with debug logging:
```bash
mvn test -Dlog4j.configurationFile=src/test/resources/log4j2.xml -Dorg.slf4j.simpleLogger.defaultLogLevel=DEBUG
```

## 📋 Best Practices

1. **Page Object Model**: All page interactions through page objects
2. **Explicit Waits**: Use WebDriverWait instead of Thread.sleep
3. **Data-Driven**: Locale configurations in JSON files
4. **Logging**: Comprehensive logging for debugging
5. **Screenshots**: Capture evidence for failures
6. **Parallel Execution**: Maximize test execution efficiency
7. **Clean Code**: Follow Java conventions and clean code principles

## 🤝 Contributing

1. Follow the existing code structure and patterns
2. Add appropriate test documentation
3. Ensure all tests pass before submitting
4. Update this README for any new features

## 📄 License

This project is created for educational and testing purposes.

## 📞 Support

For issues and questions:
1. Check the troubleshooting section
2. Review logs in `target/logs/`
3. Check test reports for detailed error information 