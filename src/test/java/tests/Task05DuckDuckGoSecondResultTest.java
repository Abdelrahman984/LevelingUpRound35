package tests;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.DuckDuckGoHomePage;
import pages.DuckDuckGoResultsPage;

public class Task05DuckDuckGoSecondResultTest extends BaseTest {
    /**
     * Open Google Chrome
     * Navigate to [https://duckduckgo.com/]
     * Search for [Cucumber IO]
     * Assert that the link of the second result contains [https://www.linkedin.com]
     * Close Google Chrome
     */
    @Test
    public void verifyDuckDuckGoSecondResult() {
        DuckDuckGoHomePage duckDuckGoHomePage = new DuckDuckGoHomePage(driver);
        duckDuckGoHomePage.open();

        DuckDuckGoResultsPage resultsPage = duckDuckGoHomePage.search("Cucumber IO");
        String secondResultLink = resultsPage.getNthResultLink(2);
        Assert.assertTrue(
                secondResultLink != null && secondResultLink.contains("https://www.linkedin.com"),
                "Expected second result link to contain 'https://www.linkedin.com', but found: " + secondResultLink
        );
    }
}