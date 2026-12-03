package tests;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.DuckDuckGoHomePage;

public class Task01DuckDuckGoTitleTest extends BaseTest {
    /**
     * Open Google Chrome
     * Navigate to [https://duckduckgo.com/]
     * Assert that the page title is [Google]
     * Close Google Chrome
     */
    @Test
    public void verifyDuckDuckGoPageTitle() {
        DuckDuckGoHomePage duckDuckGoHomePage = new DuckDuckGoHomePage(driver);
        duckDuckGoHomePage.open();
        Assert.assertEquals(duckDuckGoHomePage.getTitle(), "Google", "DuckDuckGo page title mismatch.");
    }
}
