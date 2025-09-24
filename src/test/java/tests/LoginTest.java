package tests;

import java.time.Duration;

import org.openqa.selenium.Alert;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import com.guru99.Pages.HomePage;
import com.guru99.Pages.ManagerHomePage;
import com.guru99.utils.ScreenshotHelper;

import Util.Util;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;

public class LoginTest extends BaseTest {
    private HomePage page;

    @DataProvider(name = "Credentials")
    public Object[][] credentialsProvider() {
        return new Object[][] {
                { Util.VALID_USERNAME, Util.VALID_PASSWORD, true },
                { Util.INVALID_USERNAME, Util.INVALID_PASSWORD, false },
                { Util.VALID_USERNAME, Util.INVALID_PASSWORD, false },
                { Util.INVALID_USERNAME, Util.VALID_PASSWORD, false },
        };
    }

    @BeforeMethod
    public void navigateToHomePage() {
        this.page = new HomePage(getDriver());
        this.page.openPage();
    }

    // Test methods would go here
    @Test(dataProvider = "Credentials")
    @Severity(SeverityLevel.CRITICAL)
    public void testLogin(String username, String password, boolean isValid) {
        this.page.enterUserID(username);
        this.page.enterPassword(password);
        if (isValid) {
            ManagerHomePage managerHomePage = this.page.clickLoginButton();
            // Add assertions to verify successful login
            Assert.assertTrue(managerHomePage.isManagerHomePageDisplayed(),
                    "Manager Home Page is not displayed after login.");
            Assert.assertEquals(managerHomePage.getManagerId(), "Manger Id : " + username,
                    "Manager ID does not match the logged in user.");
            // Take screenshot on successful login
            String screenshotPath = ScreenshotHelper.takeScreenshot(getDriver(), "testLogin", false);
            Assert.assertNotNull(screenshotPath, "Screenshot was not taken successfully @" + screenshotPath);
        } else {
            this.page.clickLoginButtonExpectingFailure();
            WebDriverWait wait = new WebDriverWait(getDriver(), Duration.ofSeconds(5));
            Alert alert = wait.until(ExpectedConditions.alertIsPresent());
            Assert.assertEquals(alert.getText(), "User or Password is not valid",
                    "Alert message does not match expected text.");
            alert.accept();
        }

    }

}
