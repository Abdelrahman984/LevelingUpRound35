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
        boolean headless = Boolean.parseBoolean(ConfigReader.get("Headless"));

        driver = switch (executionType) {
            case "local" -> createLocalDriver(browser, headless);
            case "grid" -> createRemoteDriver(browser, ConfigReader.get("GridUrl"), headless);
            default -> throw new IllegalArgumentException("Unsupported execution type: " + executionType);
        };
        if (!headless) {
            driver.manage().window().maximize();
        }
    }

    private WebDriver createLocalDriver(String browser, boolean headless) {
        return switch (browser) {
            case "chrome" -> new ChromeDriver(createChromeOptions(headless));
            case "firefox" -> new FirefoxDriver(createFirefoxOptions(headless));
            case "edge" -> new EdgeDriver(createEdgeOptions(headless));
            default -> throw new IllegalArgumentException("Unsupported browser: " + browser);
        };
    }

    private WebDriver createRemoteDriver(String browser, String gridUrl, boolean headless) {
        Capabilities options = switch (browser) {
            case "chrome" -> createChromeOptions(headless);
            case "firefox" -> createFirefoxOptions(headless);
            case "edge" -> createEdgeOptions(headless);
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

    private ChromeOptions createChromeOptions(boolean headless) {
        ChromeOptions options = new ChromeOptions();
        if (headless) {
            options.addArguments("--headless=new", "--window-size=1920,1080", "--no-sandbox", "--disable-dev-shm-usage");
        }
        return options;
    }

    private FirefoxOptions createFirefoxOptions(boolean headless) {
        FirefoxOptions options = new FirefoxOptions();
        if (headless) {
            options.addArguments("-headless", "--width=1920", "--height=1080");
        }
        return options;
    }

    private EdgeOptions createEdgeOptions(boolean headless) {
        EdgeOptions options = new EdgeOptions();
        if (headless) {
            options.addArguments("--headless=new", "--window-size=1920,1080");
        }
        return options;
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