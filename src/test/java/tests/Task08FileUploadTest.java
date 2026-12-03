package tests;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.FileUploadPage;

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
        String fileName = "image.jpg";
        String filePath = Paths.get("src", "test", "resources", fileName)
                .toAbsolutePath()
                .toString();

        FileUploadPage fileUploadPage = new FileUploadPage(driver);
        fileUploadPage.open();
        fileUploadPage.uploadFile(filePath);
        Assert.assertEquals(fileUploadPage.getUploadHeading(), "File Uploaded!", "Upload confirmation heading mismatch.");
        Assert.assertEquals(fileUploadPage.getUploadedFileName(), fileName, "Uploaded filename mismatch.");
    }
}
