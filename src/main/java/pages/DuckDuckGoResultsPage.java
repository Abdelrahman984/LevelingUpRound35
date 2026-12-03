package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class DuckDuckGoResultsPage extends BasePage {
    private static final By ORGANIC_RESULT_LINKS = By.cssSelector(
            "ol.react-results--main > li[data-layout='organic'] a[data-testid='result-title-a']"
    );

    public DuckDuckGoResultsPage(WebDriver driver) {
        super(driver);
    }

    private WebElement getNthResult(int n) {
        if (n < 1) {
            throw new IllegalArgumentException("Result position must be >= 1, but was: " + n);
        }
        return waitForMinimumElements(ORGANIC_RESULT_LINKS, n).get(n - 1);
    }

    public String getNthResultLink(int n) {
        return getNthResult(n).getDomAttribute("href");
    }

    public String getNthResultText(int n) {
        return getNthResult(n).getText().trim();
    }
}
