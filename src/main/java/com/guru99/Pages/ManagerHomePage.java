package com.guru99.Pages;

import org.openqa.selenium.WebDriver;

public class ManagerHomePage extends BasePage {

    final static String PAGE_URL = "https://www.demo.guru99.com/V4/manager/Managerhomepage.php";

    public ManagerHomePage(WebDriver driver) {
        super(driver, PAGE_URL);
    }

    public boolean isManagerHomePageDisplayed() {
        String Title = getDriver().getTitle();
        System.out.println("Title: " + Title);
        return Title.equals("Guru99 Bank Manager HomePage");
    }

}
