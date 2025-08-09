# 🛠️ Complete Setup Guide

## Prerequisites Installation

### 1. Java Installation (Required)

#### Windows:
1. Download Java 11+ from [Oracle](https://www.oracle.com/java/technologies/downloads/) or [OpenJDK](https://adoptium.net/)
2. Install and add to PATH
3. Verify: `java -version`

#### Linux/Mac:
```bash
# Using package manager (Ubuntu/Debian)
sudo apt update
sudo apt install openjdk-11-jdk

# Using Homebrew (Mac)
brew install openjdk@11

# Verify installation
java -version
```

### 2. Maven Installation (Required)

#### Windows:
1. Download Maven from [Apache Maven](https://maven.apache.org/download.cgi)
2. Extract to `C:\Program Files\Apache\maven`
3. Add to PATH: `C:\Program Files\Apache\maven\bin`
4. Set `MAVEN_HOME`: `C:\Program Files\Apache\maven`
5. Verify: `mvn -version`

#### Linux:
```bash
# Ubuntu/Debian
sudo apt update
sudo apt install maven

# CentOS/RHEL
sudo yum install maven

# Verify
mvn -version
```

#### Mac:
```bash
# Using Homebrew
brew install maven

# Verify
mvn -version
```

### 3. Browser Installation

Ensure you have at least one of these browsers installed:
- **Chrome** (Recommended)
- **Firefox**
- **Microsoft Edge**

## Framework Setup

### 1. Download/Clone Project
```bash
# If using Git
git clone <repository-url>
cd AI_Cursor_draft

# Or extract ZIP file and navigate to folder
cd AI_Cursor_draft
```

### 2. Install Dependencies
```bash
mvn clean install
```

### 3. Verify Setup
```bash
# Quick compilation check
mvn clean compile

# Run a single test to verify everything works
mvn test -Dtest=HomePageTests#testHomePageLoadsSuccessfully -Dbrowser=chrome -Dlocale=US
```

## Alternative Setup (Without Maven)

If you cannot install Maven, you can set up the project manually:

### 1. Download Dependencies Manually
Create a `lib` folder and download these JAR files:
- selenium-java-4.15.0.jar
- testng-7.8.0.jar
- extentreports-5.1.1.jar
- log4j-core-2.21.1.jar
- webdrivermanager-5.6.2.jar

### 2. Compile with Classpath
```bash
# Windows
javac -cp "lib/*;src/main/java;src/test/java" src/main/java/com/amex/automation/**/*.java src/test/java/com/amex/automation/**/*.java

# Linux/Mac
javac -cp "lib/*:src/main/java:src/test/java" src/main/java/com/amex/automation/**/*.java src/test/java/com/amex/automation/**/*.java
```

### 3. Run Tests with Java
```bash
# Windows
java -cp "lib/*;target/classes;target/test-classes" org.testng.TestNG src/test/resources/testng-suites/smoke-tests.xml

# Linux/Mac
java -cp "lib/*:target/classes:target/test-classes" org.testng.TestNG src/test/resources/testng-suites/smoke-tests.xml
```

## IDE Setup (Optional but Recommended)

### IntelliJ IDEA:
1. Open project as Maven project
2. Wait for dependencies to download
3. Right-click on test files → Run

### Eclipse:
1. Import as Maven project
2. Right-click project → Maven → Reload Projects
3. Run tests from Package Explorer

### VS Code:
1. Install Java Extension Pack
2. Install TestNG extension
3. Open project folder
4. Use terminal for Maven commands

## Environment Configuration

### 1. System Properties (Optional)
You can set these environment variables for default behavior:

```bash
# Windows (Command Prompt)
set BROWSER=chrome
set LOCALE=US
set HEADLESS=false

# Windows (PowerShell)
$env:BROWSER="chrome"
$env:LOCALE="US"
$env:HEADLESS="false"

# Linux/Mac
export BROWSER=chrome
export LOCALE=US
export HEADLESS=false
```

### 2. Browser-Specific Setup

#### Chrome:
- Usually works out of the box
- WebDriverManager downloads ChromeDriver automatically

#### Firefox:
- Install Firefox browser
- WebDriverManager downloads GeckoDriver automatically

#### Edge:
- Install Microsoft Edge
- WebDriverManager downloads EdgeDriver automatically

## Verification Steps

After setup, run these commands to verify everything works:

### 1. Basic Compilation
```bash
mvn clean compile
```

### 2. Run Single Test
```bash
mvn test -Dtest=HomePageTests#testHomePageLoadsSuccessfully
```

### 3. Run Smoke Tests
```bash
# Using script (recommended)
run-tests.bat --suite smoke-tests

# Using Maven directly
mvn test -DsuiteXmlFile=src/test/resources/testng-suites/smoke-tests.xml
```

### 4. Expected Success Output
```
[INFO] Tests run: 4, Failures: 0, Errors: 0, Skipped: 0, Time elapsed: 45.123 s - in TestSuite
[INFO] 
[INFO] Results:
[INFO] 
[INFO] Tests run: 4, Failures: 0, Errors: 0, Skipped: 0
[INFO] 
[INFO] BUILD SUCCESS
```

## Troubleshooting Setup Issues

### Common Issues and Solutions:

| Issue | Symptoms | Solution |
|-------|----------|----------|
| **Java not found** | `java: command not found` | Install Java and add to PATH |
| **Maven not found** | `mvn: command not found` | Install Maven and add to PATH |
| **Compilation errors** | Class not found errors | Check Java version (needs 11+) |
| **Dependencies not downloading** | Maven build fails | Check internet connection |
| **Browser not launching** | WebDriver errors | Install browsers, check versions |
| **Permission denied** | Script execution fails | `chmod +x run-tests.sh` on Unix |

### Network/Proxy Issues:
If behind corporate firewall:
```bash
# Configure Maven proxy (in ~/.m2/settings.xml)
<proxies>
  <proxy>
    <host>your-proxy-host</host>
    <port>your-proxy-port</port>
  </proxy>
</proxies>
```

### Version Compatibility:
- **Java**: 11 or higher
- **Maven**: 3.6 or higher
- **Chrome**: Any recent version
- **Firefox**: Any recent version
- **Edge**: Any recent version

## Ready to Run?

Once setup is complete, go to the [Quick Start Guide](QUICK_START.md) to run your first tests!

## Support

If you encounter issues during setup:
1. Check the error messages carefully
2. Verify all prerequisites are installed
3. Check PATH environment variables
4. Try running individual components to isolate issues
5. Review the troubleshooting section above 