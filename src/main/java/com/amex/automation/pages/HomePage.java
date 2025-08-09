package com.amex.automation.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;
import java.util.List;

public class HomePage extends BasePage {

    // Hero section elements
    @FindBy(css = "[data-module-name*='hero'], .hero-section, .main-hero")
    private WebElement heroSection;
    
    @FindBy(css = "h1, .hero-title, [data-module-name*='hero'] h1")
    private WebElement heroTitle;
    
    @FindBy(css = ".hero-subtitle, [data-module-name*='hero'] p")
    private WebElement heroSubtitle;
    
    // Primary navigation menu
    @FindBy(css = "nav[role='navigation'] a, .main-nav a")
    private List<WebElement> primaryNavigationLinks;
    
    @FindBy(css = "a[href*='credit-cards'], a[aria-label*='Credit Cards']")
    private WebElement creditCardsLink;
    
    @FindBy(css = "a[href*='charge-cards'], a[aria-label*='Charge Cards']")
    private WebElement chargeCardsLink;
    
    @FindBy(css = "a[href*='business'], a[aria-label*='Business']")
    private WebElement businessLink;
    
    @FindBy(css = "a[href*='travel'], a[aria-label*='Travel']")
    private WebElement travelLink;
    
    // Featured products section
    @FindBy(css = "[data-module-name*='featured'], .featured-cards, .product-grid")
    private WebElement featuredProductsSection;
    
    @FindBy(css = "[data-module-name*='featured'] .card, .featured-cards .card, .product-card")
    private List<WebElement> featuredProductCards;
    
    // Benefits and offers section
    @FindBy(css = "[data-module-name*='benefits'], .benefits-section")
    private WebElement benefitsSection;
    
    @FindBy(css = "[data-module-name*='offers'], .offers-section")
    private WebElement offersSection;
    
    // Language/Country selector
    @FindBy(css = "[data-module-name*='country-selector'], .country-selector, .language-selector")
    private WebElement countrySelector;
    
    @FindBy(css = "select[name*='country'], select[aria-label*='Country']")
    private WebElement countryDropdown;
    
    // Social media links
    @FindBy(css = "a[href*='facebook'], a[aria-label*='Facebook']")
    private WebElement facebookLink;
    
    @FindBy(css = "a[href*='twitter'], a[aria-label*='Twitter']")
    private WebElement twitterLink;
    
    @FindBy(css = "a[href*='linkedin'], a[aria-label*='LinkedIn']")
    private WebElement linkedinLink;
    
    @FindBy(css = "a[href*='instagram'], a[aria-label*='Instagram']")
    private WebElement instagramLink;

    public HomePage(WebDriver driver) {
        super(driver);
    }

    /**
     * Navigate to American Express homepage for specific locale
     */
    public HomePage navigateToHomePage(String url) {
        logger.info("Navigating to American Express homepage: {}", url);
        driver.get(url);
        waitForPageLoad();
        acceptCookiesIfPresent();
        return this;
    }

    /**
     * Verify homepage is loaded correctly
     */
    public boolean isHomePageLoaded() {
        try {
            waitForElementToBeVisible(heroSection);
            boolean isLoaded = heroSection.isDisplayed() && header.isDisplayed();
            logger.debug("Homepage loaded status: {}", isLoaded);
            return isLoaded;
        } catch (Exception e) {
            logger.error("Error checking if homepage is loaded: {}", e.getMessage());
            return false;
        }
    }

    /**
     * Get hero section title text
     */
    public String getHeroTitle() {
        try {
            waitForElementToBeVisible(heroTitle);
            String title = heroTitle.getText();
            logger.debug("Hero title: {}", title);
            return title;
        } catch (Exception e) {
            logger.error("Error getting hero title: {}", e.getMessage());
            return "";
        }
    }

    /**
     * Get hero section subtitle text
     */
    public String getHeroSubtitle() {
        try {
            waitForElementToBeVisible(heroSubtitle);
            String subtitle = heroSubtitle.getText();
            logger.debug("Hero subtitle: {}", subtitle);
            return subtitle;
        } catch (Exception e) {
            logger.error("Error getting hero subtitle: {}", e.getMessage());
            return "";
        }
    }

    /**
     * Click on Credit Cards navigation link
     */
    public void clickCreditCardsLink() {
        try {
            waitForElementToBeClickable(creditCardsLink);
            creditCardsLink.click();
            logger.debug("Clicked Credit Cards link");
        } catch (Exception e) {
            logger.error("Error clicking Credit Cards link: {}", e.getMessage());
        }
    }

    /**
     * Click on Business navigation link
     */
    public void clickBusinessLink() {
        try {
            waitForElementToBeClickable(businessLink);
            businessLink.click();
            logger.debug("Clicked Business link");
        } catch (Exception e) {
            logger.error("Error clicking Business link: {}", e.getMessage());
        }
    }

    /**
     * Click on Travel navigation link
     */
    public void clickTravelLink() {
        try {
            waitForElementToBeClickable(travelLink);
            travelLink.click();
            logger.debug("Clicked Travel link");
        } catch (Exception e) {
            logger.error("Error clicking Travel link: {}", e.getMessage());
        }
    }

    /**
     * Get count of featured product cards
     */
    public int getFeaturedProductCardsCount() {
        try {
            scrollToElement(featuredProductsSection);
            int count = featuredProductCards.size();
            logger.debug("Featured product cards count: {}", count);
            return count;
        } catch (Exception e) {
            logger.error("Error getting featured product cards count: {}", e.getMessage());
            return 0;
        }
    }

    /**
     * Check if benefits section is visible
     */
    public boolean isBenefitsSectionVisible() {
        try {
            scrollToElement(benefitsSection);
            boolean isVisible = benefitsSection.isDisplayed();
            logger.debug("Benefits section visible: {}", isVisible);
            return isVisible;
        } catch (Exception e) {
            logger.debug("Benefits section not found or not visible");
            return false;
        }
    }

    /**
     * Check if offers section is visible
     */
    public boolean isOffersSectionVisible() {
        try {
            scrollToElement(offersSection);
            boolean isVisible = offersSection.isDisplayed();
            logger.debug("Offers section visible: {}", isVisible);
            return isVisible;
        } catch (Exception e) {
            logger.debug("Offers section not found or not visible");
            return false;
        }
    }

    /**
     * Get all primary navigation links text
     */
    public List<String> getPrimaryNavigationLinksText() {
        return primaryNavigationLinks.stream()
                .map(WebElement::getText)
                .filter(text -> !text.trim().isEmpty())
                .peek(text -> logger.debug("Navigation link text: {}", text))
                .toList();
    }

    /**
     * Check if country selector is present
     */
    public boolean isCountrySelectorPresent() {
        try {
            boolean isPresent = countrySelector.isDisplayed();
            logger.debug("Country selector present: {}", isPresent);
            return isPresent;
        } catch (Exception e) {
            logger.debug("Country selector not found");
            return false;
        }
    }

    /**
     * Check if social media links are present
     */
    public boolean areSocialMediaLinksPresent() {
        int socialLinksCount = 0;
        
        try {
            if (facebookLink.isDisplayed()) socialLinksCount++;
        } catch (Exception ignored) {}
        
        try {
            if (twitterLink.isDisplayed()) socialLinksCount++;
        } catch (Exception ignored) {}
        
        try {
            if (linkedinLink.isDisplayed()) socialLinksCount++;
        } catch (Exception ignored) {}
        
        try {
            if (instagramLink.isDisplayed()) socialLinksCount++;
        } catch (Exception ignored) {}
        
        boolean hasLinks = socialLinksCount > 0;
        logger.debug("Social media links present: {} (count: {})", hasLinks, socialLinksCount);
        return hasLinks;
    }

    /**
     * Verify page content for specific locale
     */
    public boolean verifyLocaleSpecificContent(String expectedTitle, String expectedLoginText) {
        boolean titleMatches = getPageTitle().contains(expectedTitle);
        boolean loginTextMatches = isLoginButtonVisible();
        
        logger.debug("Title matches: {}, Login button visible: {}", titleMatches, loginTextMatches);
        return titleMatches && loginTextMatches;
    }
} 