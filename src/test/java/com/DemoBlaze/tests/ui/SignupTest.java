package com.DemoBlaze.tests.ui;


import com.DemoBlaze.drivers.GUIDriver;
import com.DemoBlaze.drivers.UITest;
import com.DemoBlaze.pages.SignupPage;
import com.DemoBlaze.pages.components.NavigationBarComponent;
import com.DemoBlaze.tests.BaseTest;
import com.DemoBlaze.utils.TimeManager;
import com.DemoBlaze.utils.dataReader.JsonReader;
import io.qameta.allure.*;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

@Epic("DemoBlaze")
@Feature("User Registration")
@Owner("Ahmed Abdelwahab")
@UITest
public class SignupTest extends BaseTest
{
    String timeStamp = TimeManager.getTimestamp();


    @Test
    @Story("Successful User Registration")
    @Severity(SeverityLevel.BLOCKER)
    @Description("Verify that sign up successful with valid username and password")
    public void verifyAccountCreated() {
        //precondition create user account (api using rest assured)
        new SignupPage(driver).
                navigate()
                .clickSignup()
                .enterUserName(testData.getJsonData("data.username")+ timeStamp)
                .enterPassword(testData.getJsonData("data.password"))
                .clickSignupButton()
                .verifyAccountCreated(testData.getJsonData("data.successMSG"))
                .acceptAlert();
    }



    @Test
    @Story("Duplicate User Registration Validation")
    @Severity(SeverityLevel.CRITICAL)
    @Description("Verify that user cannot sign up with the same username twice")
    public void verifyErrorMessageWhenAccountCreatedBefore() {
        //precondition create user account (api using rest assured)
       /* new SignupPage(driver).
                navigate()
                .clickSignup()
                .enterUserName(testData.getJsonData("data.username")+ timeStamp)
                .enterPassword(testData.getJsonData("data.password"))
                .clickSignupButton()
                .verifyAccountCreated(testData.getJsonData("data.successMSG"))
                .acceptAlert();*/


        new SignupPage(driver).
                navigate()
                .clickSignup()
                .enterUserName(testData.getJsonData("data.username")+ timeStamp)
                .enterPassword(testData.getJsonData("data.password"))
                .clickSignupButton()
                .verifyAccountCreated(testData.getJsonData("data.failMSG"))
                .acceptAlert();
    }


    @Test
    @Story("User Login Verification")
    @Severity(SeverityLevel.CRITICAL)
    @Description("Verify that signed in username is displayed correctly")
    public void verifyVisibleNameForSignedInUser() throws InterruptedException {
        //precondition create user account (api using rest assured)
        String USERNAME=testData.getJsonData("data.username")+ timeStamp;
        String PASSWORD=testData.getJsonData("data.password");
       /* new SignupPage(driver).
                navigate()
                .clickSignup()
                .enterUserName(USERNAME)
                .enterPassword(PASSWORD)
                .clickSignupButton()
                .verifyAccountCreated(testData.getJsonData("data.successMSG"))
                .acceptAlert();*/
        new SignupPage(driver)
                .navigate().clickLogin(USERNAME,PASSWORD);

        new SignupPage(driver)
                .navigate()
                .verifyNewUserSignupVisible(USERNAME);
    }


    //Configurations
    @BeforeClass
    protected void preCondition() {
        testData = new JsonReader("product-data");
    }
    @BeforeMethod
    public void setUp() {
        driver = new GUIDriver();
        new NavigationBarComponent(driver).navigate();
        driver.browser().closeExtensionTab();
    }

    @AfterMethod
    public void tearDown() {
        driver.quitDriver();
    }
}
