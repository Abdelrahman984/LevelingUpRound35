package base;

import org.openqa.selenium.Capabilities;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;
import org.openqa.selenium.remote.LocalFileDetector;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import utils.ConfigReader;

import java.net.MalformedURLException;
import java.net.URI;

public abstract class BaseTest {
    protected WebDriver driver;

    protected String getBrowser() {
        return ConfigReader.get("TargetBrowser");
    }

    @BeforeMethod
    public void setup() {
        String browser = getBrowser().trim().toLowerCase();
        String executionType = ConfigReader.get("ExecutionType").toLowerCase();

        driver = switch (executionType) {
            case "local" -> createLocalDriver(browser);
            case "grid" -> createRemoteDriver(browser, ConfigReader.get("GridUrl"));
            default -> throw new IllegalArgumentException("Unsupported execution type: " + executionType);
        };
        driver.manage().window().maximize();
    }

    private WebDriver createLocalDriver(String browser) {
        return switch (browser) {
            case "chrome" -> new ChromeDriver();
            case "firefox" -> new FirefoxDriver();
            case "edge" -> new EdgeDriver();
            default -> throw new IllegalArgumentException("Unsupported browser: " + browser);
        };
    }

    private WebDriver createRemoteDriver(String browser, String gridUrl) {
        Capabilities options = switch (browser) {
            case "chrome" -> new ChromeOptions();
            case "firefox" -> new FirefoxOptions();
            case "edge" -> new EdgeOptions();
            default -> throw new IllegalArgumentException("Unsupported browser: " + browser);
        };
        try {
            RemoteWebDriver remoteDriver = new RemoteWebDriver(URI.create(gridUrl).toURL(), options);
            remoteDriver.setFileDetector(new LocalFileDetector());
            return remoteDriver;
        } catch (MalformedURLException | IllegalArgumentException e) {
            throw new IllegalArgumentException("Invalid GridUrl: " + gridUrl, e);
        }
    }

    @AfterMethod(alwaysRun = true)
    public void teardown() {
        if (driver != null) {
            try {
                driver.quit();
            } finally {
                driver = null;
            }
        }
    }
}