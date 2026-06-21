package com.DemoBlaze.drivers;

import com.DemoBlaze.utils.dataReader.PropertyReader;
import org.openqa.selenium.WebDriver;

public abstract class AbstractDriver {
    protected final String remoteHost = PropertyReader.getProperty("remoteHost");
    protected final String remotePort = PropertyReader.getProperty("remotePort");

    protected String downloadPath = System.getProperty("user.dir") + "\\src\\test\\resources\\downloads";

    public abstract WebDriver createDriver();
}
