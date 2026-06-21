package com.DemoBlaze.pages;

import com.DemoBlaze.drivers.GUIDriver;
import com.DemoBlaze.utils.dataReader.PropertyReader;
import io.qameta.allure.Step;
import org.openqa.selenium.By;

public class SignupPage {

    private final GUIDriver driver;
    public SignupPage(GUIDriver driver) {

        this.driver = driver;
    }

    //vars
    private static final String productDetailsEndpoint = "/index.html";
    //locators
    private final By Signup = By.id("signin2");
    private final By login = By.id("login2");
    private final By loginUser=By.id("loginusername");
    private final By loginPassword=By.id("loginpassword");
    private final By loginButton=By.xpath("//*[@id=\"logInModal\"]/div/div/div[3]/button[2]");
    private final By Username = By.id("sign-username");
    private final By Password = By.xpath("//*[@id=\"sign-password\"]");
    private final By signupButton = By.xpath("//*[@id=\"signInModal\"]//button[2]");
    private final By signupLabel = By.id("nameofuser");


    //actions
    public SignupPage navigate() {
        driver.browser().navigateTo(PropertyReader.getProperty("baseUrlWeb") + productDetailsEndpoint);
        return this;
    }

    @Step("enter user name")
    public SignupPage clickSignup() {
        driver.element().click(Signup);
        return this;
    }

    @Step("enter user name")
    public SignupPage clickLogin(String loginName,String loginPass) throws InterruptedException {
        driver.element().click(login);
        driver.element().type(loginUser, loginName);
        driver.element().type(loginPassword, loginPass);
        driver.element().click(loginButton);
        Thread.sleep(2000);
        return this;
    }

    @Step("enter user name")
    public SignupPage enterUserName(String username) {
        driver.element().type(Username, username);
        return this;
    }
    @Step("enter password")
    public SignupPage enterPassword(String password) {
        driver.element().type(Password, password);
        return this;
    }
    @Step("click signup button")
    public SignupPage clickSignupButton() {
        driver.element().click(signupButton);
        return this;
    }

    @Step("accept alert message")
    public SignupPage acceptAlert() {
        driver.alert().acceptAlert();
        return this;
    }
    @Step("accept alert message")
    public SignupPage getAlertText() {
        driver.alert().getAlertText();
        return this;
    }



    //validations

    @Step("Verify new user signup visible")
    public SignupPage verifyNewUserSignupVisible(String NAME) {
        String actualText = driver.element().getText(signupLabel);
        driver.verification().Equals(actualText,"Welcome "+ NAME, "New user signup is not visible");
        return this;
    }


    @Step("Verify register error message{errorExpected}")
    public SignupPage verifyAccountCreated(String errorExpected) {
        String actualMessage = driver.alert().getAlertText();
        driver.verification().Equals(actualMessage, errorExpected, "Register error message is not as expected");
        return this;
    }




}
