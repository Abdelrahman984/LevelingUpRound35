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

        String imagePath = Paths.get("src", "test", "resources", "image.jpg")
                .toAbsolutePath()
                .toString();

        WebElement fileInput = wait.until(
                ExpectedConditions.presenceOfElementLocated(By.id("file-upload"))
        );
        fileInput.sendKeys(imagePath);

        driver.findElement(By.id("file-submit")).click();

        WebElement uploadedFile = wait.until(
                ExpectedConditions.visibilityOfElementLocated(By.id("uploaded-files"))
        );
        Assert.assertEquals(uploadedFile.getText().trim(), "image.jpg", "Uploaded filename mismatch");
    }
}
