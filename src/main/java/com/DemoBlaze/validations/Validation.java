package com.DemoBlaze.validations;

import com.DemoBlaze.utils.logs.LogsManager;
import org.openqa.selenium.WebDriver;
import org.testng.ITestResult;
import org.testng.asserts.SoftAssert;

//Soft Assertion
public class Validation extends BaseAssertion {

    private static SoftAssert softAssert = new SoftAssert();
    private static boolean used = false; //flag to track usage

    public Validation() {
        super();
    }

    public Validation(WebDriver driver) {
        super(driver);
    }

    @Override
    protected void assertTrue(boolean condition, String message) {
        used = true; //mark as used
        softAssert.assertTrue(condition, message);

    }

    @Override
    protected void assertFalse(boolean condition, String message) {
        used = true; //mark as used
        softAssert.assertFalse(condition, message);

    }

    @Override
    protected void assertEquals(Object actual, Object expected, String message) {
        used = true; //mark as used
        softAssert.assertEquals(actual, expected, message);

    }

    public static void assertAll(ITestResult result) {
        if (!used) return; //no assertions made, skip
        try {
            softAssert.assertAll();
        } catch (AssertionError e) {
            LogsManager.error("Assertion failed: " + e.getMessage());
            result.setStatus(ITestResult.FAILURE);
            result.setThrowable(e);
        } finally {
            softAssert = new SoftAssert();
        }
    }

}
