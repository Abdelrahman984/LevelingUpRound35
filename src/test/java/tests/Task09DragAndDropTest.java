package tests;

import base.BaseTest;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.testng.Assert;
import org.testng.annotations.Test;

public class Task09DragAndDropTest extends BaseTest {
    /**
     * Open Google Chrome
     * Navigate to [https://jqueryui.com/resources/demos/droppable/default.html]
     * Drag [Drag me to my target] and drop it on [Drop here]
     * Assert that the text has been changed to [Dropped!]
     * Close Google Chrome
     */
    @Test
    public void verifyDroppedMessageAppeared() {
        driver.get("https://jqueryui.com/resources/demos/droppable/default.html");

        WebElement source = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("draggable")));
        WebElement target = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("droppable")));

        Actions actions = new Actions(driver);
        actions.dragAndDrop(source, target).perform();

        Assert.assertEquals(
                target.getText().trim(),
                "Dropped!",
                "Expected target box text to change to 'Dropped!' after drag-and-drop."
        );
    }
}
