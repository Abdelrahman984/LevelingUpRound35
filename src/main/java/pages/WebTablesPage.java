package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class WebTablesPage extends BasePage {
    private static final String URL = "https://www.w3schools.com/html/html_tables.asp";
    private static final By countryLocator = By.xpath("//table[@id='customers']//td[normalize-space(.)='Ernst Handel']/following-sibling::td[2]");

    public WebTablesPage(WebDriver driver) {
        super(driver);
    }

    public void open() {
        driver.get(URL);
    }

    public String countryName() {
        return waitForVisibility(countryLocator).getText().trim();
    }
}
