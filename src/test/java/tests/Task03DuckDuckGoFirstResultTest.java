package tests;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.DuckDuckGoHomePage;
import pages.DuckDuckGoResultsPage;

public class Task03DuckDuckGoFirstResultTest extends BaseTest {
    /**
     * Open Google Chrome
     * Navigate to [https://duckduckgo.com/]
     * Search for [Selenium WebDriver]
     * Assert that the link of the first result is [https://www.selenium.dev/documentation/webdriver/]
     * Close Google Chrome
     */
    @Test
    public void verifyDuckDuckGoFirstResult() {
        DuckDuckGoHomePage duckDuckGoHomePage = new DuckDuckGoHomePage(driver);
        duckDuckGoHomePage.open();

        DuckDuckGoResultsPage resultsPage = duckDuckGoHomePage.search("Selenium WebDriver");
        String expectedUrl = "https://www.selenium.dev/documentation/webdriver/";

        String actualUrl = resultsPage.getNthResultLink(1);
        Assert.assertEquals(actualUrl, expectedUrl, "First DuckDuckGo search result URL mismatch.");
    }
}
