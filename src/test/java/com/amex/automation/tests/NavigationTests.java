package com.amex.automation.tests;

import com.amex.automation.base.BaseTest;
import org.testng.annotations.Test;
import static org.assertj.core.api.Assertions.assertThat;

public class NavigationTests extends BaseTest {

    @Test(description = "Verify Credit Cards navigation link functionality")
    public void testCreditCardsNavigation() {
        logStep("Navigate to American Express homepage");
        navigateToHomePage();
        
        logStep("Click Credit Cards navigation link");
        homePage.clickCreditCardsLink();
        waitFor(3); // Wait for page to load
        
        logStep("Verify navigation to credit cards section");
        String currentUrl = homePage.getCurrentUrl();
        logAssertion("Navigated to credit cards: " + currentUrl, 
                    currentUrl.toLowerCase().contains("credit") || 
                    currentUrl.toLowerCase().contains("cards"));
        
        assertThat(currentUrl.toLowerCase())
            .as("URL should contain credit or cards related content")
            .anyMatch(url -> url.contains("credit") || url.contains("cards") || url.contains("card"));
        
        takeScreenshot("credit_cards_navigation_" + getCurrentLocale());
    }

    @Test(description = "Verify Business navigation link functionality")
    public void testBusinessNavigation() {
        logStep("Navigate to American Express homepage");
        navigateToHomePage();
        
        logStep("Click Business navigation link");
        homePage.clickBusinessLink();
        waitFor(3); // Wait for page to load
        
        logStep("Verify navigation to business section");
        String currentUrl = homePage.getCurrentUrl();
        logAssertion("Navigated to business section: " + currentUrl, 
                    currentUrl.toLowerCase().contains("business"));
        
        assertThat(currentUrl.toLowerCase())
            .as("URL should contain business related content")
            .contains("business");
        
        takeScreenshot("business_navigation_" + getCurrentLocale());
    }

    @Test(description = "Verify Travel navigation link functionality")
    public void testTravelNavigation() {
        logStep("Navigate to American Express homepage");
        navigateToHomePage();
        
        logStep("Click Travel navigation link");
        homePage.clickTravelLink();
        waitFor(3); // Wait for page to load
        
        logStep("Verify navigation to travel section");
        String currentUrl = homePage.getCurrentUrl();
        logAssertion("Navigated to travel section: " + currentUrl, 
                    currentUrl.toLowerCase().contains("travel"));
        
        assertThat(currentUrl.toLowerCase())
            .as("URL should contain travel related content")
            .contains("travel");
        
        takeScreenshot("travel_navigation_" + getCurrentLocale());
    }

    @Test(description = "Verify login button navigation")
    public void testLoginButtonNavigation() {
        logStep("Navigate to American Express homepage");
        navigateToHomePage();
        
        logStep("Verify login button is visible");
        boolean loginVisible = homePage.isLoginButtonVisible();
        assertThat(loginVisible).as("Login button should be visible").isTrue();
        
        logStep("Click login button");
        homePage.clickLoginButton();
        waitFor(3); // Wait for page to load
        
        logStep("Verify navigation to login page");
        String currentUrl = homePage.getCurrentUrl();
        logAssertion("Navigated to login: " + currentUrl, 
                    currentUrl.toLowerCase().contains("login") || 
                    currentUrl.toLowerCase().contains("signin") ||
                    currentUrl.toLowerCase().contains("log-in"));
        
        // Login URL might vary across locales, so we check for common patterns
        boolean isLoginPage = currentUrl.toLowerCase().contains("login") || 
                             currentUrl.toLowerCase().contains("signin") ||
                             currentUrl.toLowerCase().contains("log-in") ||
                             currentUrl.toLowerCase().contains("auth");
        
        assertThat(isLoginPage)
            .as("Should navigate to login/authentication page")
            .isTrue();
        
        takeScreenshot("login_navigation_" + getCurrentLocale());
    }

    @Test(description = "Verify apply button navigation")
    public void testApplyButtonNavigation() {
        logStep("Navigate to American Express homepage");
        navigateToHomePage();
        
        logStep("Verify apply button is visible");
        boolean applyVisible = homePage.isApplyButtonVisible();
        assertThat(applyVisible).as("Apply button should be visible").isTrue();
        
        logStep("Click apply button");
        homePage.clickApplyButton();
        waitFor(3); // Wait for page to load
        
        logStep("Verify navigation to application page");
        String currentUrl = homePage.getCurrentUrl();
        logAssertion("Navigated to application: " + currentUrl, 
                    currentUrl.toLowerCase().contains("apply") || 
                    currentUrl.toLowerCase().contains("application") ||
                    currentUrl.toLowerCase().contains("signup"));
        
        // Apply URL might vary across locales, so we check for common patterns
        boolean isApplicationPage = currentUrl.toLowerCase().contains("apply") || 
                                   currentUrl.toLowerCase().contains("application") ||
                                   currentUrl.toLowerCase().contains("signup") ||
                                   currentUrl.toLowerCase().contains("register");
        
        assertThat(isApplicationPage)
            .as("Should navigate to application/signup page")
            .isTrue();
        
        takeScreenshot("apply_navigation_" + getCurrentLocale());
    }

    @Test(description = "Verify navigation links accessibility and count")
    public void testNavigationLinksAccessibility() {
        logStep("Navigate to American Express homepage");
        navigateToHomePage();
        
        logStep("Get all navigation links");
        var navigationLinks = homePage.getNavigationLinks();
        logAssertion("Navigation links found: " + navigationLinks.size(), 
                    navigationLinks.size() > 0);
        
        assertThat(navigationLinks)
            .as("Navigation links should be present")
            .isNotEmpty();
        
        logStep("Verify minimum number of navigation links");
        assertThat(navigationLinks.size())
            .as("Should have at least 3 navigation links")
            .isGreaterThanOrEqualTo(3);
        
        logStep("Verify navigation links are clickable");
        int clickableCount = 0;
        for (var link : navigationLinks) {
            try {
                if (link.isEnabled() && link.isDisplayed()) {
                    clickableCount++;
                }
            } catch (Exception e) {
                logger.debug("Link not accessible: {}", e.getMessage());
            }
        }
        
        logAssertion("Clickable navigation links: " + clickableCount, clickableCount > 0);
        assertThat(clickableCount)
            .as("At least some navigation links should be clickable")
            .isGreaterThan(0);
        
        takeScreenshot("navigation_accessibility_" + getCurrentLocale());
    }

    @Test(description = "Verify footer links accessibility")
    public void testFooterLinksAccessibility() {
        logStep("Navigate to American Express homepage");
        navigateToHomePage();
        
        logStep("Get all footer links");
        var footerLinks = homePage.getFooterLinks();
        logAssertion("Footer links found: " + footerLinks.size(), 
                    footerLinks.size() > 0);
        
        assertThat(footerLinks)
            .as("Footer links should be present")
            .isNotEmpty();
        
        logStep("Verify minimum number of footer links");
        assertThat(footerLinks.size())
            .as("Should have at least 5 footer links")
            .isGreaterThanOrEqualTo(5);
        
        logStep("Verify footer links are accessible");
        int accessibleCount = 0;
        for (var link : footerLinks) {
            try {
                if (link.isEnabled()) {
                    accessibleCount++;
                }
            } catch (Exception e) {
                logger.debug("Footer link not accessible: {}", e.getMessage());
            }
        }
        
        logAssertion("Accessible footer links: " + accessibleCount, accessibleCount > 0);
        assertThat(accessibleCount)
            .as("At least some footer links should be accessible")
            .isGreaterThan(0);
        
        takeScreenshot("footer_accessibility_" + getCurrentLocale());
    }

    @Test(description = "Verify browser back functionality after navigation")
    public void testBrowserBackFunctionality() {
        logStep("Navigate to American Express homepage");
        navigateToHomePage();
        String homePageUrl = homePage.getCurrentUrl();
        
        logStep("Navigate to credit cards section");
        homePage.clickCreditCardsLink();
        waitFor(3);
        
        String creditCardsUrl = homePage.getCurrentUrl();
        logAssertion("Navigated away from homepage", !creditCardsUrl.equals(homePageUrl));
        
        logStep("Use browser back button");
        homePage.getDriver().navigate().back();
        waitFor(3);
        
        logStep("Verify back to homepage");
        String backUrl = homePage.getCurrentUrl();
        boolean isBackToHome = backUrl.equals(homePageUrl) || 
                              backUrl.contains(homePageUrl.split("\\?")[0]); // Ignore query parameters
        
        logAssertion("Successfully navigated back to homepage", isBackToHome);
        assertThat(isBackToHome)
            .as("Should navigate back to homepage")
            .isTrue();
        
        takeScreenshot("browser_back_functionality_" + getCurrentLocale());
    }

    @Test(description = "Verify page refresh maintains locale")
    public void testPageRefreshMaintainsLocale() {
        logStep("Navigate to American Express homepage");
        navigateToHomePage();
        
        String originalUrl = homePage.getCurrentUrl();
        String originalTitle = homePage.getPageTitle();
        
        logStep("Refresh the page");
        homePage.getDriver().navigate().refresh();
        waitFor(3);
        
        logStep("Verify locale is maintained after refresh");
        String refreshedUrl = homePage.getCurrentUrl();
        String refreshedTitle = homePage.getPageTitle();
        
        logAssertion("URL maintained after refresh", 
                    refreshedUrl.equals(originalUrl) || 
                    refreshedUrl.split("\\?")[0].equals(originalUrl.split("\\?")[0]));
        
        logAssertion("Title maintained after refresh", 
                    refreshedTitle.equals(originalTitle));
        
        boolean localeCorrect = isCorrectLocale();
        assertThat(localeCorrect)
            .as("Locale should be maintained after page refresh")
            .isTrue();
        
        takeScreenshot("page_refresh_locale_" + getCurrentLocale());
    }
} 