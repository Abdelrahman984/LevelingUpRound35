package tests;

import base.BaseTest;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.util.List;

public class Task06CheckboxesTest extends BaseTest {
    /**
     * Open Google Chrome
     * Navigate to [http://the-internet.herokuapp.com/checkboxes]
     * Check Checkbox 1
     * Assert that both Checkboxes are checked
     * Close Google Chrome
     */
    @Test
    public void verifyBothCheckboxesAreChecked() {
        driver.get("http://the-internet.herokuapp.com/checkboxes");

        By checkboxLocator = By.cssSelector("form#checkboxes input[type='checkbox']");
        List<WebElement> checkboxes = wait.until(
                ExpectedConditions.numberOfElementsToBe(checkboxLocator, 2)
        );

        WebElement checkbox1 = checkboxes.get(0);
        WebElement checkbox2 = checkboxes.get(1);

        if (!checkbox1.isSelected()) {
            wait.until(ExpectedConditions.elementToBeClickable(checkbox1)).click();
        }

        Assert.assertTrue(checkbox1.isSelected(), "Checkbox 1 should be checked.");
        Assert.assertTrue(checkbox2.isSelected(), "Checkbox 2 should be checked.");
    }
}
