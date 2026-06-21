package com.DemoBlaze.tests.ui;

import com.DemoBlaze.drivers.GUIDriver;
import com.DemoBlaze.drivers.UITest;
import com.DemoBlaze.pages.ProductPage;
import com.DemoBlaze.pages.components.NavigationBarComponent;
import com.DemoBlaze.tests.BaseTest;
import com.DemoBlaze.utils.dataReader.JsonReader;
import io.qameta.allure.*;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

@Epic("DemoBlaze")
@Feature("Product Details")
@Owner("Ahmed Abdelwahab")
@UITest
public class ProductTest extends BaseTest {



    @Test
    @Story("View Product Details")
    @Severity(SeverityLevel.NORMAL)
    @Description("Validate product details on Product page")
    public void validateProductDetailsOnProductPage() {
        new ProductPage(driver)
                .navigate()
                .validateProductDetailsINProductPage(
                        testData.getJsonData("product2.name"),
                        testData.getJsonData("product2.price"),
                        testData.getJsonData("product2.description")
                );
    }

    @Test
    @Story("Add Product To Cart")
    @Severity(SeverityLevel.CRITICAL)
    @Description("Validate adding product to cart from Product page")
    public void validateAddingProductToCartFromProductPage() {
        new ProductPage(driver)
                .navigate()
                .clickOnAddToCart()
                .validateItemAddedLabel(testData.getJsonData("messages.cartAdded"))
                .acceptAlert();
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
