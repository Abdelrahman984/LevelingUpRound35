package tests;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;

public class Task01DuckDuckGoTitleTest extends BaseTest {
    /**
     * Open Google Chrome
     * Navigate to [https://duckduckgo.com/]
     * Assert that the page title is [Google]
     * Close Google Chrome
     */
    @Test
    public void verifyDuckDuckGoPageTitle() {
        driver.get("https://duckduckgo.com/");
        String title = driver.getTitle();
        Assert.assertEquals(title, "Google", "DuckDuckGo page title mismatch.");
    }
}
