package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class DuckDuckGoResultsPage extends BasePage {
    public DuckDuckGoResultsPage(WebDriver driver) {
        super(driver);
    }

    public String getNthResultLink(int n) {
        By nthResultLinkLocator = By.cssSelector("ol.react-results--main > li[data-layout='organic']:nth-of-type(" + n + ") a[data-testid='result-title-a']");
        return waitForVisibility(nthResultLinkLocator).getDomAttribute("href");
    }
}
