package com.DemoBlaze.pages.components;

import com.DemoBlaze.drivers.GUIDriver;
import com.DemoBlaze.pages.*;
import com.DemoBlaze.utils.dataReader.PropertyReader;
import com.DemoBlaze.utils.logs.LogsManager;
import io.qameta.allure.Step;
import org.openqa.selenium.By;

public class NavigationBarComponent {
    private final GUIDriver driver;
    public NavigationBarComponent(GUIDriver driver) {
        this.driver = driver;
    }

    //locators
    private final By homeButton = By.xpath("//li[@class='nav-item active']");
    private final By contactUsButton = By.xpath("//a[text()='Contact']");
    private final By aboutUs = By.xpath("//a[text()='About us']");
    private final By cartButton = By.id("cartur");
    private final By signupButton = By.xpath("signin2");
    private final By loginButton = By.xpath("login2");
    private final By logoutButton = By.xpath("logout2");
    private final By userLabel = By.tagName("nameofuser");




    //actions
    @Step("Navigate to Home Page")
    public NavigationBarComponent navigate()
    {
        driver.browser().navigateTo(PropertyReader.getProperty("baseUrlWeb"));
        return this;
    }
    @Step("Click on Home Button")
    public NavigationBarComponent clickOnHomeButton ()
    {
        driver.element().click(homeButton);
        return this;
    }

    @Step("Click on Cart Button")
    public CartPage clickOnCartButton()
    {
        driver.element().click(cartButton);
        return new CartPage(driver);
    }
    @Step("Click on Logout Button")
    public NavigationBarComponent clickOnLogoutButton()
    {
        driver.element().click(logoutButton);
        return this;
    }
    @Step("Click on Signup Button")
    public NavigationBarComponent clickOnSignupButton()
    {
        driver.element().click(signupButton);
        return this;
    }
    @Step("Click on Login Button")
    public NavigationBarComponent clickLoginButton()
    {
        driver.element().click(loginButton);
        return  this;
    }

    @Step("Click on ContactUs Button Button")
    public NavigationBarComponent clickOnContactUsButton()
    {
        driver.element().click(contactUsButton);
        return this;
    }

    @Step("Click on aboutContactUs Button Button")
    public NavigationBarComponent clickOnAboutUsButton()
    {
        driver.element().click(aboutUs);
        return this;
    }


    //validations

    @Step("Verify User Label")
    public NavigationBarComponent verifyUserLabel (String expectedName)
    {
        String actualName = driver.element().getText(userLabel);
        LogsManager.info("Verifying user label: " + actualName);
        driver.verification().Equals(actualName,expectedName, "User label does not match. Expected: " + expectedName + ", Actual: " + actualName);
        return this;

    }

}
