package com.amex.automation.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import java.time.Duration;
import java.util.List;

public abstract class BasePage {
    protected static final Logger logger = LogManager.getLogger(BasePage.class);
    protected WebDriver driver;
    protected WebDriverWait wait;
    
    // Common header elements
    @FindBy(css = "[data-module-name='axp-header']")
    protected WebElement header;
    
    @FindBy(css = "a[aria-label*='Log In'], a[href*='login'], button[aria-label*='Log In']")
    protected WebElement loginButton;
    
    @FindBy(css = "a[href*='apply'], button[aria-label*='Apply']")
    protected WebElement applyButton;
    
    @FindBy(css = "[data-module-name='axp-header'] nav a")
    protected List<WebElement> navigationLinks;
    
    // Cookie consent and privacy elements
    @FindBy(css = "#consent-prompt, .cookie-banner, [id*='cookie'], [class*='cookie']")
    protected WebElement cookieBanner;
    
    @FindBy(css = "button[id*='accept'], button[class*='accept'], button[aria-label*='Accept']")
    protected WebElement acceptCookiesButton;
    
    // Footer elements
    @FindBy(css = "footer, [data-module-name*='footer']")
    protected WebElement footer;
    
    @FindBy(css = "footer a, [data-module-name*='footer'] a")
    protected List<WebElement> footerLinks;
    
    // Search functionality
    @FindBy(css = "input[type='search'], input[placeholder*='Search']")
    protected WebElement searchInput;
    
    @FindBy(css = "button[type='submit'], button[aria-label*='Search']")
    protected WebElement searchButton;

    public BasePage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(30));
        PageFactory.initElements(driver, this);
        logger.debug("Initialized {} page object", this.getClass().getSimpleName());
    }

    /**
     * Wait for page to load completely
     */
    public void waitForPageLoad() {
        wait.until(ExpectedConditions.visibilityOf(header));
        logger.debug("Page loaded successfully: {}", driver.getCurrentUrl());
    }

    /**
     * Get page title
     */
    public String getPageTitle() {
        String title = driver.getTitle();
        logger.debug("Page title: {}", title);
        return title;
    }

    /**
     * Get current URL
     */
    public String getCurrentUrl() {
        String url = driver.getCurrentUrl();
        logger.debug("Current URL: {}", url);
        return url;
    }

    /**
     * Check if login button is present and visible
     */
    public boolean isLoginButtonVisible() {
        try {
            boolean isVisible = loginButton.isDisplayed();
            logger.debug("Login button visible: {}", isVisible);
            return isVisible;
        } catch (Exception e) {
            logger.debug("Login button not found or not visible");
            return false;
        }
    }

    /**
     * Check if apply/sign up button is present and visible
     */
    public boolean isApplyButtonVisible() {
        try {
            boolean isVisible = applyButton.isDisplayed();
            logger.debug("Apply button visible: {}", isVisible);
            return isVisible;
        } catch (Exception e) {
            logger.debug("Apply button not found or not visible");
            return false;
        }
    }

    /**
     * Accept cookies if banner is present
     */
    public void acceptCookiesIfPresent() {
        try {
            if (cookieBanner.isDisplayed()) {
                logger.debug("Cookie banner found, attempting to accept cookies");
                wait.until(ExpectedConditions.elementToBeClickable(acceptCookiesButton));
                acceptCookiesButton.click();
                logger.debug("Cookies accepted successfully");
                Thread.sleep(1000); // Brief wait for banner to disappear
            }
        } catch (Exception e) {
            logger.debug("No cookie banner found or unable to accept cookies: {}", e.getMessage());
        }
    }

    /**
     * Get all navigation links
     */
    public List<WebElement> getNavigationLinks() {
        logger.debug("Retrieved {} navigation links", navigationLinks.size());
        return navigationLinks;
    }

    /**
     * Get all footer links
     */
    public List<WebElement> getFooterLinks() {
        logger.debug("Retrieved {} footer links", footerLinks.size());
        return footerLinks;
    }

    /**
     * Click login button
     */
    public void clickLoginButton() {
        wait.until(ExpectedConditions.elementToBeClickable(loginButton));
        loginButton.click();
        logger.debug("Clicked login button");
    }

    /**
     * Click apply button
     */
    public void clickApplyButton() {
        wait.until(ExpectedConditions.elementToBeClickable(applyButton));
        applyButton.click();
        logger.debug("Clicked apply button");
    }

    /**
     * Scroll to element
     */
    protected void scrollToElement(WebElement element) {
        ((org.openqa.selenium.JavascriptExecutor) driver)
            .executeScript("arguments[0].scrollIntoView(true);", element);
        logger.debug("Scrolled to element");
    }

    /**
     * Wait for element to be clickable
     */
    protected void waitForElementToBeClickable(WebElement element) {
        wait.until(ExpectedConditions.elementToBeClickable(element));
    }

    /**
     * Wait for element to be visible
     */
    protected void waitForElementToBeVisible(WebElement element) {
        wait.until(ExpectedConditions.visibilityOf(element));
    }
} 