package com.DemoBlaze.tests.ui;

import com.DemoBlaze.drivers.GUIDriver;
import com.DemoBlaze.drivers.UITest;
import com.DemoBlaze.pages.CartPage;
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
@Feature("Shopping Cart")
@Owner("Ahmed Abdelwahab")
@UITest
public class CartTest extends BaseTest
{
    @Test
    @Story("Remove Product From Cart")
    @Severity(SeverityLevel.NORMAL)
    @Description("Validate removing product from cart")
    public void validateRemovingProductFromCart() throws InterruptedException {
        new ProductPage(driver)
                .navigate()
                .clickOnAddToCart()
                .validateItemAddedLabel(testData.getJsonData("messages.cartAdded"))
                .acceptAlert();

        new CartPage(driver)
                .navigate()
                .verifyProductDeleteFromCart();
    }


    @Test
    @Story("View Product Details In Cart")
    @Severity(SeverityLevel.NORMAL)
    @Description("Validate product details on cart")
    public void validateProductDetailsOnCart() {
        new ProductPage(driver)
                .navigate()
                .clickOnAddToCart()
                .validateItemAddedLabel(testData.getJsonData("messages.cartAdded"))
                .acceptAlert();
        new CartPage(driver)
                .navigate()
                .verifyProductDetailsOnCart(
                        testData.getJsonData("product3.name"),
                        testData.getJsonData("product3.price"),
                        testData.getJsonData("product3.total"));
    }


    @Test
    @Story("Checkout Navigation")
    @Severity(SeverityLevel.CRITICAL)
    @Description("Validate checkout process")
    public void checkout() {
        new CartPage(driver)
                .navigate()
                .clickOnPlaceOrderToCheckout();
    }


    @Test
    @Story("Checkout Validation")
    @Severity(SeverityLevel.CRITICAL)
    @Description("Validate checkout process without adding data")
    public void validateCheckoutWithoutAddingData() {
        new ProductPage(driver)
                .navigate()
                .clickOnAddToCart()
                .validateItemAddedLabel(testData.getJsonData("messages.cartAdded"))
                .acceptAlert();

        new CartPage(driver)
                .navigate()
                .clickOnPlaceOrderToCheckout()
                .verifyFailedPurchaseIfDataDidNotEntered(testData.getJsonData("cartMessages.emptyCart"));
    }


    @Test
    @Story("Successful Checkout")
    @Severity(SeverityLevel.BLOCKER)
    @Description("Validate checkout process after enter data")
    public void validateCheckoutAfterEnterData() {
        new ProductPage(driver)
                .navigate()
                .clickOnAddToCart()
                .validateItemAddedLabel(testData.getJsonData("messages.cartAdded"))
                .acceptAlert();

        new CartPage(driver)
                .navigate()
                .enterDataToCheckOut()
                .verifySuccessfullyPurchase(testData.getJsonData("cartMessages.cartAdded"));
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
