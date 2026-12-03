package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class WebTablesPage extends BasePage {
    private static final String URL = "https://www.w3schools.com/html/html_tables.asp";

    public WebTablesPage(WebDriver driver) {
        super(driver);
    }

    public WebTablesPage open() {
        driver.get(URL);
        return this;
    }

    private By countryLocatorForCompany(String companyName) {
        return By.xpath("//table[@id='customers']//td[normalize-space(.)='" + companyName + "']/following-sibling::td[2]");
    }

    public String getCountryByCompany(String companyName) {
        return waitForVisibility(countryLocatorForCompany(companyName)).getText().trim();
    }
}
