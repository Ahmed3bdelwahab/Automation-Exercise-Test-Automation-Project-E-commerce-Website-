package com.DemoBlaze.media;

import com.DemoBlaze.utils.TimeManager;
import com.DemoBlaze.utils.logs.LogsManager;
import com.DemoBlaze.utils.report.AllureAttachmentManager;
import org.apache.commons.io.FileUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

import java.io.File;

public class ScreenshotsManager {
    public static final String SCREENSHOTS_PATH = "test-output/screenshots/";

    //take full page screenshot
    public static void takeFullPageScreenshot(WebDriver driver, String screenshotName) {
        try {
            //Capture screenshot as a file using TakesScreenshot
            File screenshotSrc = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);

            //save screenshot to a file if needed
            File screenshotFile = new File(SCREENSHOTS_PATH + screenshotName + "-" + TimeManager.getTimestamp() + ".png");
            FileUtils.copyFile(screenshotSrc, screenshotFile);

            // attach screenshot to allure report
            AllureAttachmentManager.attachScreenshot(screenshotName, screenshotFile.getAbsolutePath());

            LogsManager.info("Screenshot taken: " + screenshotFile.getAbsolutePath());
        } catch (Exception e) {
            LogsManager.error("Failed to take screenshot: " + e.getMessage());
        }
    }

    //take screenshot for a specific element
    public static void takeElementScreenshot(WebDriver driver, By elementLocator) {
        try {
            //Capture screenshot as a file using TakesScreenshot
            String ariaName = driver.findElement(elementLocator).getAccessibleName();
            File screenshotSrc = driver.findElement(elementLocator).getScreenshotAs(OutputType.FILE);

            //save screenshot to a file if needed
            File screenshotFile = new File(SCREENSHOTS_PATH + ariaName + "-" + TimeManager.getTimestamp() + ".png");
            FileUtils.copyFile(screenshotSrc, screenshotFile);

            //attach screenshot to allure report for specific element
            AllureAttachmentManager.attachScreenshot(ariaName, screenshotFile.getAbsolutePath());

            LogsManager.info("Screenshot taken: " + screenshotFile.getAbsolutePath());
        } catch (Exception e) {
            LogsManager.error("Failed to take screenshot: " + e.getMessage());
        }
    }
}
