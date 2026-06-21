package com.DemoBlaze.utils.actions;

import com.DemoBlaze.utils.WaitManager;
import com.DemoBlaze.utils.logs.LogsManager;
import org.openqa.selenium.WebDriver;

public class AlertActions {
    private final WebDriver driver;
    private final WaitManager waitManager;

    public AlertActions(WebDriver driver) {
        this.driver = driver;
        this.waitManager = new WaitManager(driver);
    }

    /**
     * Accept the alert
     */
    public void acceptAlert() {
        waitManager.fluentWait().until(d ->
        {
            try {
                d.switchTo().alert().accept();
                return true;
            } catch (Exception e) {
                LogsManager.error("Failed to accept alert:", e.getMessage());
                return false;
            }
        });
    }

    /**
     * Dismiss the alert
     */
    public void dismissAlert() {
        waitManager.fluentWait().until(d ->
        {
            try {
                d.switchTo().alert().dismiss();
                return true;
            } catch (Exception e) {
                LogsManager.error("Failed to dismiss alert:", e.getMessage());
                return false;
            }
        });
    }

    /**
     * get text from alert
     *
     * @return the text from the alert, or null if the alert is not present or the text is empty
     */
    public String getAlertText() {
        return waitManager.fluentWait().until(d ->
        {
            try {
                String text = d.switchTo().alert().getText();
                return !text.isEmpty() ? text : null;
            } catch (Exception e) {
                LogsManager.error("Failed to get text from alert:", e.getMessage());
                return null;
            }
        });
    }

    /**
     * send text to alert
     *
     * @param text the text to be sent to the alert
     */
    public void sendTextToAlert(String text) {
        waitManager.fluentWait().until(d ->
        {
            try {
                d.switchTo().alert().sendKeys(text);
                return true;
            } catch (Exception e) {
                LogsManager.error("Failed to send text to alert:", e.getMessage());
                return false;
            }
        });
    }
}
