package com.guru99.utils;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.text.SimpleDateFormat;
import java.util.Date;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

public class ScreenshotHelper {
    public static String takeScreenshot(WebDriver driver, String testName, boolean isFailure) {
        // Add timestamp for uniqueness
        String timestamp = new SimpleDateFormat("yyyyMMdd_HHmmss").format(new Date());

        String status = isFailure ? "failure" : "success";
        String fileName = "screenshots/" + testName + "_" + status + "_" + timestamp + ".png";

        try {
            File srcFile = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
            File destFile = new File(fileName);
            Files.copy(srcFile.toPath(), destFile.toPath());
            return destFile.getAbsolutePath(); // useful for reports
        } catch (IOException e) {
            e.printStackTrace();
            return null;
        }
    }
}
