package tests;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.DuckDuckGoHomePage;
import pages.DuckDuckGoResultsPage;

public class Task04FirefoxSearchTest extends BaseTest {
//    @Override
//    protected String getBrowser() {
//        return "firefox";
//    }

    /**
     * Open Mozilla Firefox
     * Navigate to [https://duckduckgo.com/]
     * Search for [TestNG]
     * Assert that the text of the fourth result is [TestNG Tutorial]
     * Close Mozilla Firefox
     */
    @Test
    public void verifyFirefoxFourthResult() {
        DuckDuckGoHomePage duckDuckGoHomePage = new DuckDuckGoHomePage(driver);
        duckDuckGoHomePage.open();

        DuckDuckGoResultsPage resultsPage = duckDuckGoHomePage.search("TestNG");
        String fourthResultText = resultsPage.getNthResultText(4);
        Assert.assertEquals(fourthResultText, "TestNG Tutorial", "Fourth DuckDuckGo search result text mismatch.");
    }
}