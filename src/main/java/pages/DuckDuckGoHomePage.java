package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class DuckDuckGoHomePage extends BasePage {
    private static final String URL = "https://duckduckgo.com/";
    private static final By LOGO_LOCATOR = By.cssSelector("a[aria-label='Learn about DuckDuckGo'] svg[aria-label='DuckDuckGo']");
    private static final By SEARCH_INPUT_LOCATOR = By.cssSelector("[name='q']");

    public DuckDuckGoHomePage(WebDriver driver) {
        super(driver);
    }

    public DuckDuckGoHomePage open() {
        driver.get(URL);
        return this;
    }

    public boolean isLogoDisplayed() {
        return isAnyElementDisplayed(LOGO_LOCATOR);
    }

    public DuckDuckGoResultsPage search(String text) {
        typeAndSubmit(SEARCH_INPUT_LOCATOR, text);
        return new DuckDuckGoResultsPage(driver);
    }
}
