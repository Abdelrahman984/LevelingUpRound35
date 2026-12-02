package tests;

import base.BaseTest;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.testng.Assert;
import org.testng.annotations.Test;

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
        driver.get("https://duckduckgo.com/");
        WebElement searchInput = wait.until(
                ExpectedConditions.visibilityOfElementLocated(By.cssSelector("[name='q']"))
        );
        searchInput.clear();
        searchInput.sendKeys("Selenium WebDriver", Keys.ENTER);

        String expectedUrl = "https://www.selenium.dev/documentation/webdriver/";
        WebElement firstResultLink = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.cssSelector("ol.react-results--main > li[data-layout='organic'] a[data-testid='result-title-a']")
                )
        );
        String actualUrl = firstResultLink.getDomAttribute("href");
        Assert.assertEquals(actualUrl, expectedUrl, "First DuckDuckGo search result URL mismatch.");
    }
}
