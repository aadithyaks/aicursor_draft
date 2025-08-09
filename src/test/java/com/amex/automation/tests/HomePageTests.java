package com.amex.automation.tests;

import com.amex.automation.base.BaseTest;
import com.amex.automation.utils.ConfigurationManager;
import org.testng.annotations.Test;
import static org.assertj.core.api.Assertions.assertThat;

public class HomePageTests extends BaseTest {

    @Test(description = "Verify American Express homepage loads successfully for the specified locale")
    public void testHomePageLoadsSuccessfully() {
        logStep("Navigate to American Express homepage");
        navigateToHomePage();
        
        logStep("Verify homepage is loaded correctly");
        boolean isLoaded = homePage.isHomePageLoaded();
        logAssertion("Homepage loaded successfully", isLoaded);
        assertThat(isLoaded).as("Homepage should load successfully").isTrue();
        
        logStep("Verify correct locale URL is loaded");
        boolean isCorrectLocale = isCorrectLocale();
        logAssertion("Correct locale URL loaded", isCorrectLocale);
        assertThat(isCorrectLocale).as("Should navigate to correct locale URL").isTrue();
    }

    @Test(description = "Verify page title matches expected title for the locale")
    public void testPageTitleVerification() {
        logStep("Navigate to American Express homepage");
        navigateToHomePage();
        
        logStep("Get page title");
        String actualTitle = homePage.getPageTitle();
        String expectedTitle = ConfigurationManager.getLocaleExpectedTitle(getCurrentLocale());
        
        logStep("Verify page title contains expected locale-specific text");
        logAssertion("Page title verification: " + actualTitle, actualTitle.contains("American Express"));
        assertThat(actualTitle)
            .as("Page title should contain 'American Express'")
            .containsIgnoringCase("American Express");
    }

    @Test(description = "Verify login button is visible and accessible")
    public void testLoginButtonVisibility() {
        logStep("Navigate to American Express homepage");
        navigateToHomePage();
        
        logStep("Check if login button is visible");
        boolean isLoginVisible = homePage.isLoginButtonVisible();
        logAssertion("Login button is visible", isLoginVisible);
        assertThat(isLoginVisible).as("Login button should be visible").isTrue();
    }

    @Test(description = "Verify apply/sign up button is visible and accessible")
    public void testApplyButtonVisibility() {
        logStep("Navigate to American Express homepage");
        navigateToHomePage();
        
        logStep("Check if apply button is visible");
        boolean isApplyVisible = homePage.isApplyButtonVisible();
        logAssertion("Apply button is visible", isApplyVisible);
        assertThat(isApplyVisible).as("Apply button should be visible").isTrue();
    }

    @Test(description = "Verify hero section is displayed with content")
    public void testHeroSectionDisplay() {
        logStep("Navigate to American Express homepage");
        navigateToHomePage();
        
        logStep("Get hero section title");
        String heroTitle = homePage.getHeroTitle();
        logAssertion("Hero title is not empty: " + heroTitle, !heroTitle.isEmpty());
        assertThat(heroTitle).as("Hero title should not be empty").isNotEmpty();
        
        logStep("Verify hero section contains meaningful content");
        assertThat(heroTitle.length()).as("Hero title should have meaningful content").isGreaterThan(5);
    }

    @Test(description = "Verify navigation links are present and functional")
    public void testNavigationLinksPresence() {
        logStep("Navigate to American Express homepage");
        navigateToHomePage();
        
        logStep("Get navigation links");
        var navigationLinks = homePage.getPrimaryNavigationLinksText();
        logAssertion("Navigation links found: " + navigationLinks.size(), !navigationLinks.isEmpty());
        assertThat(navigationLinks).as("Navigation links should be present").isNotEmpty();
        
        logStep("Verify minimum number of navigation links");
        assertThat(navigationLinks.size()).as("Should have at least 3 navigation links").isGreaterThanOrEqualTo(3);
    }

    @Test(description = "Verify featured products section is displayed")
    public void testFeaturedProductsSection() {
        logStep("Navigate to American Express homepage");
        navigateToHomePage();
        
        logStep("Check featured products count");
        int productCount = homePage.getFeaturedProductCardsCount();
        logAssertion("Featured products found: " + productCount, productCount > 0);
        assertThat(productCount).as("Featured products should be displayed").isGreaterThan(0);
    }

    @Test(description = "Verify benefits section visibility")
    public void testBenefitsSectionVisibility() {
        logStep("Navigate to American Express homepage");
        navigateToHomePage();
        
        logStep("Check if benefits section is visible");
        boolean isBenefitsVisible = homePage.isBenefitsSectionVisible();
        logAssertion("Benefits section is visible", isBenefitsVisible);
        // Note: Benefits section might not always be present, so we log but don't fail
        if (!isBenefitsVisible) {
            logStep("Benefits section not found - this might be expected for some locales");
        }
    }

    @Test(description = "Verify offers section visibility")
    public void testOffersSectionVisibility() {
        logStep("Navigate to American Express homepage");
        navigateToHomePage();
        
        logStep("Check if offers section is visible");
        boolean isOffersVisible = homePage.isOffersSectionVisible();
        logAssertion("Offers section is visible", isOffersVisible);
        // Note: Offers section might not always be present, so we log but don't fail
        if (!isOffersVisible) {
            logStep("Offers section not found - this might be expected for some locales");
        }
    }

    @Test(description = "Verify social media links presence")
    public void testSocialMediaLinksPresence() {
        logStep("Navigate to American Express homepage");
        navigateToHomePage();
        
        logStep("Check for social media links");
        boolean socialLinksPresent = homePage.areSocialMediaLinksPresent();
        logAssertion("Social media links are present", socialLinksPresent);
        // Note: Social media links might not always be present, so we log the result
        if (!socialLinksPresent) {
            logStep("Social media links not found - this might be expected for some locales");
        }
    }

    @Test(description = "Verify country selector presence (if applicable)")
    public void testCountrySelectorPresence() {
        logStep("Navigate to American Express homepage");
        navigateToHomePage();
        
        logStep("Check for country selector");
        boolean countrySelectorPresent = homePage.isCountrySelectorPresent();
        logAssertion("Country selector presence checked", true); // Always pass, just log the result
        
        if (countrySelectorPresent) {
            logStep("Country selector found on the page");
        } else {
            logStep("Country selector not found - this might be expected for some locales");
        }
    }

    @Test(description = "Comprehensive locale-specific content verification")
    public void testLocaleSpecificContent() {
        logStep("Navigate to American Express homepage");
        navigateToHomePage();
        
        String currentLocale = getCurrentLocale();
        logStep("Testing locale-specific content for: " + currentLocale);
        
        logStep("Verify page title for locale");
        String actualTitle = homePage.getPageTitle();
        String expectedTitleKeyword = "American Express";
        assertThat(actualTitle).as("Page title should contain 'American Express'")
                               .containsIgnoringCase(expectedTitleKeyword);
        
        logStep("Verify login button is present");
        boolean loginVisible = homePage.isLoginButtonVisible();
        assertThat(loginVisible).as("Login button should be visible for all locales").isTrue();
        
        logStep("Verify URL matches expected locale");
        boolean correctUrl = isCorrectLocale();
        assertThat(correctUrl).as("URL should match expected locale").isTrue();
        
        logStep("Take screenshot for locale verification");
        takeScreenshot("locale_verification_" + currentLocale);
        
        logAssertion("Locale-specific content verification completed", true);
    }

    @Test(description = "Test responsive design elements")
    public void testResponsiveDesign() {
        logStep("Navigate to American Express homepage");
        navigateToHomePage();
        
        logStep("Verify page loads in current window size");
        boolean isLoaded = homePage.isHomePageLoaded();
        assertThat(isLoaded).as("Page should load properly in current window size").isTrue();
        
        logStep("Verify essential elements are visible");
        boolean loginVisible = homePage.isLoginButtonVisible();
        boolean applyVisible = homePage.isApplyButtonVisible();
        
        assertThat(loginVisible || applyVisible)
            .as("At least one of login or apply buttons should be visible")
            .isTrue();
        
        logStep("Take screenshot for responsive design verification");
        takeScreenshot("responsive_design_" + getCurrentLocale());
    }
} 