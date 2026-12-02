package tests;

import base.BaseTest;
import org.openqa.selenium.By;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.Test;

public class Task02DuckDuckGoLogoTest extends BaseTest {
    /**
     * Open Google Chrome
     * Navigate to [https://duckduckgo.com/]
     * Assert that the DuckDuckGo logo is displayed
     * Close Google Chrome
     */
    @Test
    public void verifyDuckDuckGoLogoIsDisplayed() {
        driver.get("https://duckduckgo.com/");

        // Targets <svg aria-label="DuckDuckGo"> nested inside <a aria-label="Learn about DuckDuckGo">.
        By logoLocator = By.cssSelector("a[aria-label='Learn about DuckDuckGo'] svg[aria-label='DuckDuckGo']");

        // Wait up to 10 seconds until at least one matched responsive SVG variant is visible on screen
        boolean isAnyLogoDisplayed;
        try {
            isAnyLogoDisplayed = Boolean.TRUE.equals(
                    wait.until(d -> d.findElements(logoLocator).stream().anyMatch(WebElement::isDisplayed))
            );
        } catch (TimeoutException e) {
            isAnyLogoDisplayed = false;
        }

        Assert.assertTrue(isAnyLogoDisplayed, "DuckDuckGo logo is not displayed.");
    }
}