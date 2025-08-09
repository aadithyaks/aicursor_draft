@echo off
echo ===============================================
echo American Express Multi-Locale Test Framework
echo ===============================================
echo.

:: Set default values
set MAVEN_OPTS=-Xmx2g -XX:MaxPermSize=512m
set SUITE=parallel-locale-tests
set BROWSER=chrome
set LOCALE=US
set HEADLESS=false
set THREAD_COUNT=8

:: Parse command line arguments
:parse
if "%~1"=="" goto execute
if "%~1"=="--suite" (
    set SUITE=%~2
    shift
    shift
    goto parse
)
if "%~1"=="--browser" (
    set BROWSER=%~2
    shift
    shift
    goto parse
)
if "%~1"=="--locale" (
    set LOCALE=%~2
    shift
    shift
    goto parse
)
if "%~1"=="--headless" (
    set HEADLESS=%~2
    shift
    shift
    goto parse
)
if "%~1"=="--threads" (
    set THREAD_COUNT=%~2
    shift
    shift
    goto parse
)
if "%~1"=="--help" goto help
shift
goto parse

:execute
echo Configuration:
echo - Suite: %SUITE%
echo - Browser: %BROWSER%
echo - Locale: %LOCALE%
echo - Headless: %HEADLESS%
echo - Thread Count: %THREAD_COUNT%
echo.

:: Create necessary directories
if not exist "target\logs" mkdir "target\logs"
if not exist "target\screenshots" mkdir "target\screenshots"
if not exist "target\extent-reports" mkdir "target\extent-reports"

echo Starting test execution...
echo.

:: Run Maven tests with parameters
mvn clean test ^
    -Dsuite=%SUITE% ^
    -Dbrowser=%BROWSER% ^
    -Dlocale=%LOCALE% ^
    -Headless=%HEADLESS% ^
    -DthreadCount=%THREAD_COUNT% ^
    -Dmaven.test.failure.ignore=true

echo.
echo ===============================================
echo Test execution completed!
echo ===============================================
echo.
echo Reports generated:
echo - TestNG Reports: target\surefire-reports\index.html
echo - Extent Reports: target\extent-reports\
echo - Screenshots: target\screenshots\
echo - Logs: target\logs\
echo.
goto end

:help
echo.
echo Usage: run-tests.bat [options]
echo.
echo Options:
echo   --suite [suite_name]     Test suite to run (default: parallel-locale-tests)
echo                           Available: parallel-locale-tests, smoke-tests, cross-browser-tests, data-driven-tests
echo   --browser [browser]      Browser to use (default: chrome)
echo                           Available: chrome, firefox, edge, chrome_headless
echo   --locale [locale]        Locale to test (default: US)
echo                           Available: US, UK, CANADA, AUSTRALIA, GERMANY, FRANCE, JAPAN, INDIA
echo   --headless [true/false]  Run in headless mode (default: false)
echo   --threads [number]       Number of parallel threads (default: 8)
echo   --help                   Show this help message
echo.
echo Examples:
echo   run-tests.bat
echo   run-tests.bat --suite smoke-tests --browser chrome --locale US
echo   run-tests.bat --suite cross-browser-tests --threads 4
echo   run-tests.bat --suite parallel-locale-tests --headless true
echo.

:end
pause 