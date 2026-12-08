package tests;

import base.BaseTest;
import models.SearchTestData;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.DuckDuckGoHomePage;
import pages.DuckDuckGoResultsPage;
import utils.JsonReader;

public class Task11ExternalDataSearchTest extends BaseTest {
    @Test
    public void verifyFirstResultFromExternalData() {
        SearchTestData testData = JsonReader.readFromResources("testdata/duckduckgo-search.json", SearchTestData.class);

        DuckDuckGoHomePage duckDuckGoHomePage = new DuckDuckGoHomePage(driver);
        duckDuckGoHomePage.open();

        DuckDuckGoResultsPage resultsPage = duckDuckGoHomePage.search(testData.searchQuery());
        String expectedUrl = testData.expectedUrl();
        String actualUrl = resultsPage.getNthResultLink(1);
        Assert.assertEquals(actualUrl, expectedUrl, "First DuckDuckGo search result URL mismatch.");
    }
}
