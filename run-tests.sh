#!/bin/bash

echo "==============================================="
echo "American Express Multi-Locale Test Framework"
echo "==============================================="
echo ""

# Set default values
export MAVEN_OPTS="-Xmx2g -XX:MaxPermSize=512m"
SUITE="parallel-locale-tests"
BROWSER="chrome"
LOCALE="US"
HEADLESS="false"
THREAD_COUNT="8"

# Function to show help
show_help() {
    echo ""
    echo "Usage: ./run-tests.sh [options]"
    echo ""
    echo "Options:"
    echo "  --suite [suite_name]     Test suite to run (default: parallel-locale-tests)"
    echo "                           Available: parallel-locale-tests, smoke-tests, cross-browser-tests, data-driven-tests"
    echo "  --browser [browser]      Browser to use (default: chrome)"
    echo "                           Available: chrome, firefox, edge, chrome_headless"
    echo "  --locale [locale]        Locale to test (default: US)"
    echo "                           Available: US, UK, CANADA, AUSTRALIA, GERMANY, FRANCE, JAPAN, INDIA"
    echo "  --headless [true/false]  Run in headless mode (default: false)"
    echo "  --threads [number]       Number of parallel threads (default: 8)"
    echo "  --help                   Show this help message"
    echo ""
    echo "Examples:"
    echo "  ./run-tests.sh"
    echo "  ./run-tests.sh --suite smoke-tests --browser chrome --locale US"
    echo "  ./run-tests.sh --suite cross-browser-tests --threads 4"
    echo "  ./run-tests.sh --suite parallel-locale-tests --headless true"
    echo ""
    exit 0
}

# Parse command line arguments
while [[ $# -gt 0 ]]; do
    case $1 in
        --suite)
            SUITE="$2"
            shift 2
            ;;
        --browser)
            BROWSER="$2"
            shift 2
            ;;
        --locale)
            LOCALE="$2"
            shift 2
            ;;
        --headless)
            HEADLESS="$2"
            shift 2
            ;;
        --threads)
            THREAD_COUNT="$2"
            shift 2
            ;;
        --help)
            show_help
            ;;
        *)
            echo "Unknown option: $1"
            show_help
            ;;
    esac
done

echo "Configuration:"
echo "- Suite: $SUITE"
echo "- Browser: $BROWSER"
echo "- Locale: $LOCALE"
echo "- Headless: $HEADLESS"
echo "- Thread Count: $THREAD_COUNT"
echo ""

# Create necessary directories
mkdir -p target/logs
mkdir -p target/screenshots
mkdir -p target/extent-reports

echo "Starting test execution..."
echo ""

# Run Maven tests with parameters
mvn clean test \
    -Dsuite=$SUITE \
    -Dbrowser=$BROWSER \
    -Dlocale=$LOCALE \
    -Dheadless=$HEADLESS \
    -DthreadCount=$THREAD_COUNT \
    -Dmaven.test.failure.ignore=true

echo ""
echo "==============================================="
echo "Test execution completed!"
echo "==============================================="
echo ""
echo "Reports generated:"
echo "- TestNG Reports: target/surefire-reports/index.html"
echo "- Extent Reports: target/extent-reports/"
echo "- Screenshots: target/screenshots/"
echo "- Logs: target/logs/"
echo ""

# Open reports in default browser (optional)
if command -v xdg-open > /dev/null; then
    echo "Opening TestNG report..."
    xdg-open target/surefire-reports/index.html 2>/dev/null &
elif command -v open > /dev/null; then
    echo "Opening TestNG report..."
    open target/surefire-reports/index.html 2>/dev/null &
fi 