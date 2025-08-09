#!/bin/bash

echo "================================================================"
echo "American Express Test Automation Framework - Demo Execution"
echo "================================================================"
echo ""

echo "This demo will showcase different testing scenarios:"
echo "1. Smoke Tests (Quick validation)"
echo "2. Cross-Browser Tests (Browser compatibility)"
echo "3. Data-Driven Tests (Test data management)"
echo "4. Parallel Locale Tests (Full suite)"
echo ""

read -p "Choose demo scenario (1-4) or press Enter for guided demo: " choice

case $choice in
    1)
        echo ""
        echo "========================================"
        echo "Running Smoke Tests Demo"
        echo "========================================"
        echo ""
        echo "This will run core functionality tests across 4 key locales"
        echo "Expected duration: 5-8 minutes"
        echo ""
        ./run-tests.sh --suite smoke-tests --threads 4
        ;;
    2)
        echo ""
        echo "========================================"
        echo "Running Cross-Browser Tests Demo"
        echo "========================================"
        echo ""
        echo "This will test browser compatibility (Chrome, Firefox, Edge)"
        echo "Expected duration: 10-15 minutes"
        echo ""
        ./run-tests.sh --suite cross-browser-tests --threads 3
        ;;
    3)
        echo ""
        echo "========================================"
        echo "Running Data-Driven Tests Demo"
        echo "========================================"
        echo ""
        echo "This will demonstrate test data management capabilities"
        echo "Expected duration: 8-12 minutes"
        echo ""
        ./run-tests.sh --suite data-driven-tests --threads 2
        ;;
    4)
        echo ""
        echo "========================================"
        echo "Running Full Parallel Locale Tests Demo"
        echo "========================================"
        echo ""
        echo "This will run comprehensive tests across all locales"
        echo "Expected duration: 15-20 minutes"
        echo ""
        ./run-tests.sh --suite parallel-locale-tests --threads 8
        ;;
    *)
        echo ""
        echo "==============================================="
        echo "Guided Demo - Running Multiple Test Scenarios"
        echo "==============================================="
        echo ""

        echo "Step 1: Running Smoke Tests (US, UK, Germany, Japan)"
        echo ""
        ./run-tests.sh --suite smoke-tests --threads 4
        echo ""
        echo "Smoke tests completed! Check target/extent-reports/ for results."
        echo ""
        read -p "Press Enter to continue to next step..."

        echo "Step 2: Running Cross-Browser Tests (Chrome, Firefox, Edge)"
        echo ""
        ./run-tests.sh --suite cross-browser-tests --threads 3
        echo ""
        echo "Cross-browser tests completed!"
        echo ""
        read -p "Press Enter to continue to next step..."

        echo "Step 3: Running Data-Driven Tests"
        echo ""
        ./run-tests.sh --suite data-driven-tests --threads 2
        echo ""
        echo "Data-driven tests completed!"
        echo ""
        read -p "Press Enter to continue to final step..."

        echo "Step 4: Running Single Locale in Headless Mode"
        echo ""
        ./run-tests.sh --locale US --browser chrome_headless --threads 1
        echo ""
        echo "Headless test completed!"
        echo ""
        ;;
esac

echo ""
echo "================================================================"
echo "Demo Execution Completed!"
echo "================================================================"
echo ""
echo "Generated Reports:"
echo "- TestNG Reports: target/surefire-reports/index.html"
echo "- Extent Reports: target/extent-reports/"
echo "- Screenshots: target/screenshots/"
echo "- Logs: target/logs/"
echo ""
echo "Framework Features Demonstrated:"
echo "✓ Multi-locale testing (8 locales)"
echo "✓ Cross-browser compatibility (Chrome, Firefox, Edge)"
echo "✓ Parallel execution (configurable threads)"
echo "✓ Data-driven testing (JSON-based test data)"
echo "✓ Comprehensive reporting (ExtentReports + TestNG)"
echo "✓ Screenshot capture on failures"
echo "✓ Structured logging (Log4j2)"
echo "✓ Page Object Model implementation"
echo "✓ Configuration management"
echo "✓ Robust error handling"
echo ""
echo "Thank you for trying the American Express Test Automation Framework!"
echo ""

# Open reports in default browser (optional)
if command -v xdg-open > /dev/null; then
    echo "Opening TestNG report..."
    xdg-open target/surefire-reports/index.html 2>/dev/null &
elif command -v open > /dev/null; then
    echo "Opening TestNG report..."
    open target/surefire-reports/index.html 2>/dev/null &
fi 