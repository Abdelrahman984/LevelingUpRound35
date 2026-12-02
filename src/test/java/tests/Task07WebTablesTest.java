package tests;

import base.BaseTest;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.testng.Assert;
import org.testng.annotations.Test;

public class Task07WebTablesTest extends BaseTest {
    /**
     * Open Google Chrome
     * Navigate to [https://www.w3schools.com/html/html_tables.asp]
     * Assert that the Country for the Company [Ernst Handel] is [Austria]
     * Close Google Chrome
     */
    @Test
    public void verifyCountryForErnstHandel() {
        driver.get("https://www.w3schools.com/html/html_tables.asp");
        By countryLocator = By.xpath("//table[@id='customers']//td[normalize-space(.)='Ernst Handel']/following-sibling::td[2]");
        WebElement countryElement = wait.until(ExpectedConditions.visibilityOfElementLocated(countryLocator));
        Assert.assertEquals(countryElement.getText().trim(), "Austria", "Country for 'Ernst Handel' mismatch.");
    }
}
