package tests;

import base.BaseTest;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.nio.file.Paths;

public class Task08FileUploadTest extends BaseTest {
    /**
     * Open Google Chrome
     * Navigate to [http://the-internet.herokuapp.com/upload]
     * Upload a small image file
     * Assert that the file was uploaded successfully
     * Close Google Chrome
     */
    @Test
    public void verifyImageUpload() {
        driver.get("http://the-internet.herokuapp.com/upload");

        String fileName = "image.jpg";
        String imagePath = Paths.get("src", "test", "resources", fileName)
                .toAbsolutePath()
                .toString();

        WebElement fileInput = wait.until(
                ExpectedConditions.presenceOfElementLocated(By.id("file-upload"))
        );
        fileInput.sendKeys(imagePath);

        wait.until(ExpectedConditions.elementToBeClickable(By.id("file-submit"))).click();

        WebElement uploadHeading = wait.until(
                ExpectedConditions.visibilityOfElementLocated(By.cssSelector("div.example h3"))
        );
        WebElement uploadedFile = wait.until(
                ExpectedConditions.visibilityOfElementLocated(By.id("uploaded-files"))
        );

        Assert.assertEquals(uploadHeading.getText().trim(), "File Uploaded!", "Upload confirmation heading mismatch.");
        Assert.assertEquals(uploadedFile.getText().trim(), fileName, "Uploaded filename mismatch.");
    }
}
