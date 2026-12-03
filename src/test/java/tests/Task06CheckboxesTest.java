package tests;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.CheckboxesPage;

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
        CheckboxesPage checkboxesPage = new CheckboxesPage(driver);
        checkboxesPage.open();
        checkboxesPage.checkCheckbox(1);
        Assert.assertTrue(checkboxesPage.isCheckboxSelected(1), "Checkbox 1 should be checked.");
        Assert.assertTrue(checkboxesPage.isCheckboxSelected(2), "Checkbox 2 should be checked.");
    }
}
