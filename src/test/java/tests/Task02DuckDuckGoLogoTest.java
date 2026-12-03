package tests;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.DuckDuckGoHomePage;

public class Task02DuckDuckGoLogoTest extends BaseTest {
    /**
     * Open Google Chrome
     * Navigate to [https://duckduckgo.com/]
     * Assert that the DuckDuckGo logo is displayed
     * Close Google Chrome
     */
    @Test
    public void verifyDuckDuckGoLogoIsDisplayed() {
        DuckDuckGoHomePage duckDuckGoHomePage = new DuckDuckGoHomePage(driver);
        duckDuckGoHomePage.open();
        Assert.assertTrue(duckDuckGoHomePage.isLogoDisplayed(), "DuckDuckGo logo is not displayed.");
    }
}