package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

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

    private WebElement getCheckbox(int index) {
        if (index < 1) {
            throw new IllegalArgumentException("Checkbox index must be >= 1, but was: " + index);
        }
        return waitForMinimumElements(CHECKBOXES_LOCATOR, index).get(index - 1);
    }

    public void checkCheckbox(int index) {
        WebElement checkbox = getCheckbox(index);
        if (!checkbox.isSelected()) {
            click(checkbox);
        }
    }

    public boolean isCheckboxSelected(int index) {
        return getCheckbox(index).isSelected();
    }
}
