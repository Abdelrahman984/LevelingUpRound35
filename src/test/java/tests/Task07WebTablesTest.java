package tests;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.WebTablesPage;

public class Task07WebTablesTest extends BaseTest {
    /**
     * Open Google Chrome
     * Navigate to [https://www.w3schools.com/html/html_tables.asp]
     * Assert that the Country for the Company [Ernst Handel] is [Austria]
     * Close Google Chrome
     */
    @Test
    public void verifyCountryForErnstHandel() {
        WebTablesPage webTablesPage = new WebTablesPage(driver);
        webTablesPage.open();
        Assert.assertEquals(webTablesPage.getCountryByCompany("Ernst Handel"), "Austria", "Country for 'Ernst Handel' mismatch.");
    }
}
