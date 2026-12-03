package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;

public class DroppablePage extends BasePage {
    private static final String URL = "https://jqueryui.com/resources/demos/droppable/default.html";
    private static final By DRAGGABLE_LOCATOR = By.id("draggable");
    private static final By DROPPABLE_LOCATOR = By.id("droppable");

    public DroppablePage(WebDriver driver) {
        super(driver);
    }

    public DroppablePage open() {
        driver.get(URL);
        return this;
    }

    public DroppablePage dragBoxToTarget() {
        Actions actions = new Actions(driver);
        WebElement source = waitForVisibility(DRAGGABLE_LOCATOR);
        WebElement target = waitForVisibility(DROPPABLE_LOCATOR);
        actions.dragAndDrop(source, target).perform();
        return this;
    }

    public String getTargetText() {
        return getText(DROPPABLE_LOCATOR);
    }
}
