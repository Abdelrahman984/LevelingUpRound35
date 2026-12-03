package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class FileUploadPage extends BasePage {
    private static final String URL = "http://the-internet.herokuapp.com/upload";
    private static final By FILE_UPLOAD_INPUT = By.id("file-upload");
    private static final By FILE_SUBMIT = By.id("file-submit");
    private static final By UPLOAD_HEADING = By.cssSelector("div.example h3");
    private static final By UPLOAD_FILE_NAME = By.id("uploaded-files");

    public FileUploadPage(WebDriver driver) {
        super(driver);
    }

    public FileUploadPage open() {
        driver.get(URL);
        return this;
    }

    public FileUploadPage uploadFile(String absoluteFilePath) {
        waitForPresence(FILE_UPLOAD_INPUT).sendKeys(absoluteFilePath);
        click(FILE_SUBMIT);
        waitForVisibility(UPLOAD_FILE_NAME);
        return this;
    }

    public String getUploadHeading() {
        return waitForVisibility(UPLOAD_HEADING).getText().trim();
    }

    public String getUploadedFileName() {
        return waitForVisibility(UPLOAD_FILE_NAME).getText().trim();
    }


}
