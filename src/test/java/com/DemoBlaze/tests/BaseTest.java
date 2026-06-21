package com.DemoBlaze.tests;

import com.DemoBlaze.drivers.GUIDriver;
import com.DemoBlaze.drivers.WebDriverProvider;
import com.DemoBlaze.utils.dataReader.JsonReader;
import org.openqa.selenium.WebDriver;

public class BaseTest implements WebDriverProvider {
    protected GUIDriver driver;
    protected JsonReader testData;





    @Override
    public WebDriver getWebDriver() {
        return driver.get();
    }
}
