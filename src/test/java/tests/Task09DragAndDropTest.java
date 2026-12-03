package tests;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.DroppablePage;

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
        DroppablePage droppablePage = new DroppablePage(driver);
        droppablePage.open();
        droppablePage.dragBoxToTarget();
        Assert.assertEquals(
                droppablePage.getTargetText(),
                "Dropped!",
                "Expected target box text to change to 'Dropped!' after drag-and-drop."
        );
    }
}
