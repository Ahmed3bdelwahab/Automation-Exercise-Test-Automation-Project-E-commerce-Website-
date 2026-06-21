package com.DemoBlaze.utils.actions;

import com.DemoBlaze.utils.WaitManager;
import com.DemoBlaze.utils.dataReader.PropertyReader;
import com.DemoBlaze.utils.logs.LogsManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WindowType;

public class BrowserActions {
    private final WebDriver driver;
    private final WaitManager waitManager;


    public BrowserActions(WebDriver driver) {
        this.driver = driver;
        this.waitManager = new WaitManager(driver);    }

    //Maximize window
    public void maximizeWindow() {
        driver.manage().window().maximize();
    }

    //get current web page's URL
    public String getCurrentURL() {
        String url = driver.getCurrentUrl();
        LogsManager.info("Current URL: ", url);
        return url;
    }

    //get current web page's title
    public String getCurrentTitle() {
        return driver.getTitle();
    }

    //navigate to a specific URL
    public void navigateTo(String url) {
        //driver.navigate().to(url);
        driver.get(url);
        LogsManager.info("Navigated to URL: ", url);
    }

    //navigate back
    public void navigateBack() {
        driver.navigate().back();
    }

    //Refresh the current page
    public void refreshPage() {
        driver.navigate().refresh();
    }

    //close the current window
    public void closeCurrentWindow() {
        driver.close();
    }

    //open a new window
    public void openNewWindow() {
        driver.switchTo().newWindow(org.openqa.selenium.WindowType.WINDOW);
    }

    //open a new tab
    public void openNewTab() {
        driver.switchTo().newWindow(WindowType.WINDOW);
    }

    //close extension tab
    public void closeExtensionTab() {
        if (PropertyReader.getProperty("extensions").equalsIgnoreCase("enabled")) {
            // شيل الـ waitManager.fluentWait() واستخدم دي:
            if (driver.getWindowHandles().size() > 1) {
                String currentWindowHandle = driver.getWindowHandle();
                for (String windowHandle : driver.getWindowHandles()) {
                    if (!windowHandle.equals(currentWindowHandle))
                        driver.switchTo().window(windowHandle).close();
                }
                driver.switchTo().window(currentWindowHandle);
                LogsManager.info("Extension tab closed");
            }
        }
    }

}
