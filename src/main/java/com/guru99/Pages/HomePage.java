package com.guru99.Pages;

import org.openqa.selenium.By;
// import org.openqa.selenium.NoAlertPresentException;
import org.openqa.selenium.WebDriver;

public class HomePage extends BasePage {

    private By UserIDTextBox = By.name("uid");
    private By PasswordTextBox = By.name("password");
    private By LoginButton = By.name("btnLogin");
    private By ResetButton = By.name("btnReset");

    final static String PAGE_URL = "https://www.demo.guru99.com/V4";

    public HomePage(WebDriver driver) {
        super(driver, PAGE_URL);
    }

    public void enterUserID(String userID) {
        getDriver().findElement(UserIDTextBox).sendKeys(userID);
    }

    public void enterPassword(String password) {
        getDriver().findElement(PasswordTextBox).sendKeys(password);
    }

    public ManagerHomePage clickLoginButton() {
        getDriver().findElement(LoginButton).click();
        return new ManagerHomePage(getDriver());
    }

    public void clickResetButton() {
        getDriver().findElement(ResetButton).click();
    }

    public void clickLoginButtonExpectingFailure() {
        getDriver().findElement(LoginButton).click();
    }


}
