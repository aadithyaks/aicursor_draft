# 🚀 Quick Start Guide

## Run Your First Test (5 minutes)

### 1. Prerequisites Check
```bash
# Check Java version (should be 11+)
java -version

# Check Maven version (should be 3.6+)
mvn -version
```

### 2. Quick Test Execution

#### Option A: Use the Scripts (Recommended)

**Windows:**
```cmd
run-tests.bat --suite smoke-tests
```

**Unix/Linux/Mac:**
```bash
./run-tests.sh --suite smoke-tests
```

#### Option B: Use Maven Directly
```bash
# Run a simple test to verify setup
mvn test -Dtest=HomePageTests#testHomePageLoadsSuccessfully -Dbrowser=chrome -Dlocale=US

# Run smoke tests
mvn test -DsuiteXmlFile=src/test/resources/testng-suites/smoke-tests.xml
```

### 3. View Results

After execution, check:
- **Test Results**: `target/surefire-reports/index.html`
- **Extent Reports**: `target/extent-reports/`
- **Screenshots**: `target/screenshots/`
- **Logs**: `target/logs/automation.log`

### 4. Common First-Run Commands

```bash
# Quick smoke test (4 locales, ~5 minutes)
./run-tests.sh --suite smoke-tests

# Single locale test
./run-tests.sh --locale US --browser chrome

# Headless execution (for CI/CD)
./run-tests.sh --suite smoke-tests --headless true

# Cross-browser test
./run-tests.sh --suite cross-browser-tests --threads 3
```

### 5. Troubleshooting First Run

| Issue | Solution |
|-------|----------|
| `mvn: command not found` | Install Maven and add to PATH |
| `WebDriver not found` | Check internet connection (auto-downloads) |
| `Tests timeout` | Reduce threads: `--threads 2` |
| `Permission denied` | On Unix: `chmod +x run-tests.sh` |

### 6. Expected Output

```
===============================================
American Express Multi-Locale Test Framework
===============================================

Configuration:
- Suite: smoke-tests
- Browser: chrome
- Locale: US
- Headless: false
- Thread Count: 4

Starting test execution...

[INFO] Tests run: 16, Failures: 0, Errors: 0, Skipped: 0

===============================================
Test execution completed!
===============================================

Reports generated:
- TestNG Reports: target/surefire-reports/index.html
- Extent Reports: target/extent-reports/
- Screenshots: target/screenshots/
- Logs: target/logs/
```

## Next Steps

1. **View Reports**: Open the HTML reports to see detailed results
2. **Run Full Suite**: Try `--suite parallel-locale-tests` for complete testing
3. **Customize**: Modify locale configurations in `src/test/resources/config/`
4. **Add Tests**: Create new test methods following existing patterns

## Need Help?

- Check `README.md` for full documentation
- Review logs in `target/logs/` for detailed information
- Common issues are covered in the troubleshooting section 