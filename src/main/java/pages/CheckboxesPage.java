package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import java.util.List;

public class CheckboxesPage extends BasePage {
    private static final String URL = "http://the-internet.herokuapp.com/checkboxes";
    private static final By CHECKBOXES_LOCATOR = By.cssSelector("form#checkboxes input[type='checkbox']");

    public CheckboxesPage(WebDriver driver) {
        super(driver);
    }

    public CheckboxesPage open() {
        driver.get(URL);
        return this;
    }

    private List<WebElement> getBothCheckboxes() {
        return waitForMinimumElements(CHECKBOXES_LOCATOR, 2);
    }

    public void checkCheckbox(int i) {
        WebElement checkBox = getBothCheckboxes().get(i - 1);
        if (!checkBox.isSelected()) {
            checkBox.click();
        }
    }

    public boolean isCheckboxSelected(int i) {
        return getBothCheckboxes().get(i - 1).isSelected();
    }
}
