package tests;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;

import Util.Util;

abstract public class BaseTest {
    private WebDriver driver;
    public BaseTest() {
    }
    @BeforeClass
    public void setUp() {
        System.setProperty("webdriver.chrome.driver",Util.CHROME_DRIVER_PATH_STRING);
        ChromeOptions options = new ChromeOptions();
        options.setBinary(Util.BRAVE_BROWSER_PATH_STRING);

        // 3. Create driver with options
        driver = new ChromeDriver(options);
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

    }
    public WebDriver getDriver() {
        return driver;
    }
    public void closeDriver() {
        if (driver != null) {
            driver.quit();
        }
    }
    @AfterClass
    public void tearDown() {
        closeDriver();
    }
}
