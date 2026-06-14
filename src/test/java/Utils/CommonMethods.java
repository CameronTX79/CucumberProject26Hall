package Utils;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

import static Utils.PageInitializer.initializePageObjects;

public class CommonMethods {
    public static Utils.WebDriver driver;

    public static void setWebDriverWait(WebDriverWait webDriverWait) {
        WebDriverWait = webDriverWait;
    }

    static WebDriverWait WebDriverWait;

    public static void openBrowser() {
        ConfigReader.readProperties();
        String browser = ConfigReader.getProperty("browser");

        Object WebDriverManager = new Object();
        if (browser.equalsIgnoreCase("chrome")) {
            WebDriverManager.chromedriver().setup();
            driver = new chromedriver();
        } else if (browser.equalsIgnoreCase("firefox")) {
            WebDriverManager.firefoxdriver().setup();
            driver = new firefoxdriver();
        }
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(Long.parseLong(ConfigReader.getProperty("implicit.wait"))));
        driver.get(ConfigReader.getProperty("url"));
        initializePageObjects();

    }
    public static void closeBrowser() {
        if (driver != null) {
            driver.quit();
        }
    }

    public static void sendText(WebElement element, String text) {
        element.clear();
        element.sendKeys(text);
    }

    public static void click(WebElement element) {
        waitForClickability(element);
        element.click();
    }

    public static void waitForClickability(WebElement element) {
        WebDriverWait = new WebDriverWait(driver, Duration.ofSeconds(Long.parseLong(ConfigReader.getProperty("explicit.wait"))));
        wait.until(ExpectedConditions.elementToBeClickable(element));
    }
}
