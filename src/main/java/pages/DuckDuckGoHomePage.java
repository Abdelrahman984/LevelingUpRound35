package pages;

import org.openqa.selenium.WebDriver;

public class DuckDuckGoHomePage extends BasePage {
    private static final String URL = "https://duckduckgo.com/";

    public DuckDuckGoHomePage(WebDriver driver) {
        super(driver);
    }

    public DuckDuckGoHomePage open() {
        driver.get(URL);
        return this;
    }
}
