package com.DemoBlaze.drivers;

import com.DemoBlaze.utils.dataReader.PropertyReader;
import com.DemoBlaze.utils.logs.LogsManager;
import org.openqa.selenium.PageLoadStrategy;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;
import org.openqa.selenium.remote.RemoteWebDriver;

import java.net.URI;

public class FirefoxFactory extends AbstractDriver {

    private FirefoxOptions getoptions() {
        FirefoxOptions options = new FirefoxOptions();
        options.addArguments("--remote-allow-origins=*");
        options.addArguments("--disable-notifications");
        options.addArguments("--start-maximized");
        options.addArguments("--disable-blink-features=AutomationControlled");
        options.addArguments("--disable-infobars");
        options.addArguments("--disable-extensions");
        options.addArguments("--disable-gpu");
        options.addArguments("--disable-dev-shm-usage");
        options.addArguments("--no-sandbox");
        options.addArguments("--disable-browser-side-navigation");
        options.addArguments("--disable-features=VizDisplayCompositor");
        options.addArguments("--disable-blink-features=AutomationControlled");
        if (PropertyReader.getProperty("executionType").equalsIgnoreCase("LocalHeadless")
                || PropertyReader.getProperty("executionType").equalsIgnoreCase("Remote")) {
            options.addArguments("--headless");
        }
        options.setAcceptInsecureCerts(true);
        options.setPageLoadStrategy(PageLoadStrategy.EAGER);
        return options;

    }

    @Override
    public WebDriver createDriver() {
        if (PropertyReader.getProperty("executionType").equalsIgnoreCase("Local")
                || PropertyReader.getProperty("executionType").equalsIgnoreCase("LocalHeadless")) {
            return new FirefoxDriver(getoptions());
        } else if (PropertyReader.getProperty("executionType").equalsIgnoreCase("Remote")) {

            try {
                return new RemoteWebDriver(
                        new URI("http://" + remoteHost + ";" + remotePort + "/wd/hub").toURL(), getoptions());

            } catch (Exception e) {
                LogsManager.error("Error creating RemoteWebDriver: " + e.getMessage());
                throw new RuntimeException("Error creating RemoteWebDriver: " + e.getMessage());
            }


        } else {
            LogsManager.error("Invalid execution type specified in properties file: " + PropertyReader.getProperty("executionType"));
            throw new RuntimeException("Invalid execution type specified in properties file: " + PropertyReader.getProperty("executionType"));
        }
    }
}
