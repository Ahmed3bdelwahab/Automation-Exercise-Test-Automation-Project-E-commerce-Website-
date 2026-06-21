package com.DemoBlaze.tests.ui;

import com.DemoBlaze.drivers.GUIDriver;
import com.DemoBlaze.drivers.UITest;
import com.DemoBlaze.pages.HomePage;
import com.DemoBlaze.pages.components.NavigationBarComponent;
import com.DemoBlaze.tests.BaseTest;
import com.DemoBlaze.utils.dataReader.JsonReader;
import io.qameta.allure.*;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

@Epic("DemoBlaze")
@Feature("Home Page")
@Owner("Ahmed Abdelwahab")
@UITest
public class HomeTest extends BaseTest {


    @Test
    @Story("View Product Information")
    @Severity(SeverityLevel.NORMAL)
    @Description("Validate product details on Home page")
    public void validateProductDetailsOnHomePage() {
        new NavigationBarComponent(driver).navigate();
        new HomePage(driver)
                .validateProductDetails(
                        testData.getJsonData("product.name"),
                        testData.getJsonData("product.price"),
                        testData.getJsonData("product.description")
                );
    }

    @Test
    @Story("Navigate To Product Details")
    @Severity(SeverityLevel.CRITICAL)
    @Description("Click on product to go to product details page")
    public void clickOnProductToGoToProductDetails() {
        new HomePage(driver).navigate()
                .clickOnProduct(testData.getJsonData("product.name"))
                .validateProductDetailsINProductPage(
                        testData.getJsonData("product2.name"),
                        testData.getJsonData("product2.price"),
                        testData.getJsonData("product2.description")
                );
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
