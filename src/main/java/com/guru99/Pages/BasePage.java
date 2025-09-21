package com.guru99.Pages;

import org.openqa.selenium.WebDriver;

abstract public class BasePage {
    private WebDriver driver;
    private String pageUrl;

    public BasePage(WebDriver driver,String pageUrl) {
        this.driver = driver;
        this.pageUrl = pageUrl;
    }

    public WebDriver getDriver() {
        return driver;
    }

    public void openPage() {
        driver.get(pageUrl);
    }

    public String getPageUrl() {
        return pageUrl;
    }

}
