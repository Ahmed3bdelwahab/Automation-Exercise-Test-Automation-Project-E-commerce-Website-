package com.DemoBlaze.validations;

import com.DemoBlaze.FileUtils;
import com.DemoBlaze.utils.WaitManager;
import com.DemoBlaze.utils.actions.ElementActions;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public abstract class BaseAssertion {
    protected WebDriver driver;
    protected WaitManager waitManager;
    protected ElementActions elementActions;

    protected BaseAssertion() {

    }

    public BaseAssertion(WebDriver driver) {
        this.driver = driver;
        this.waitManager = new WaitManager(driver);
        this.elementActions = new ElementActions(driver);
    }

    protected abstract void assertTrue(boolean condition, String message);

    protected abstract void assertFalse(boolean condition, String message);

    protected abstract void assertEquals(Object actual, Object expected, String message);

    public BaseAssertion Equals(String actual, String expected, String message) {
        assertEquals(actual, expected, message);
        return this;
    }

    public void isElementVisible(By locator) {
        boolean flag = waitManager.fluentWait().until(d ->
        {
            try {
                d.findElement(locator).isDisplayed();
                return true;
            } catch (Exception e) {
                return false;

            }
        });
        assertTrue(flag, "Element located by " + locator + " is not visible.");
    }

    public void isElementNotVisible(By locator) {
        boolean flag = waitManager.fluentWait().until(d ->
        {
            try {
                return !d.findElement(locator).isDisplayed();
            } catch (Exception e) {
                return true;
            }
        });
        assertTrue(flag, "Element located by " + locator + " is still visible.");
    }

    //verify page url
    public void assertPageUrl(String expectedUrl) {
        String actualUrl = driver.getCurrentUrl();
        assertEquals(actualUrl, expectedUrl, "Expected URL: " + expectedUrl + ", but got: " + actualUrl);
    }

    //verify page title
    public void assertPageTitle(String expectedTitle) {
        String actualTitle = driver.getTitle();
        assertEquals(actualTitle, expectedTitle, "Expected Title: " + expectedTitle + ", but got: " + actualTitle);
    }

    //verify that file exists
    public void assertFileExists(String fileName, String message) {
       /* waitManager.fluentWait().until(
                d -> FileUtils.isFileExists(fileName)
        );*/
        boolean fileExists = FileUtils.isFileExist(fileName, 3);
        assertTrue(FileUtils.isFileExists(fileName), message);
    }
}
