package com.DemoBlaze.pages;

import com.DemoBlaze.drivers.GUIDriver;
import com.DemoBlaze.utils.dataReader.PropertyReader;
import com.DemoBlaze.utils.logs.LogsManager;
import io.qameta.allure.Step;
import org.openqa.selenium.By;

public class ProductPage {
    private final GUIDriver driver;
    public ProductPage(GUIDriver driver) {

        this.driver = driver;
    }

    //vars
    private static final String productDetailsEndpoint = "/prod.html?idp_=1";
    //locators
    private final By ProductName = By.xpath("//div[@class='col-md-7 col-sm-12 col-xs-12']//h2");
    private final By ProductPrice = By.xpath("//div[@class='col-md-7 col-sm-12 col-xs-12']//h3");
    private final By ProductDescription = By.xpath("//div[@class='col-md-7 col-sm-12 col-xs-12']//p");
    private final By addToCartButton = By.xpath("//a[text()='Add to cart']");

    //actions
    public ProductPage navigate() {
        driver.browser().navigateTo(PropertyReader.getProperty("baseUrlWeb") + productDetailsEndpoint);
        return this;
    }

    @Step("Click on Add to Cart for product: {productName}")
    public ProductPage clickOnAddToCart() {
        driver.element().click(addToCartButton);
        return this;
    }
    @Step("accept alert message")
    public ProductPage acceptAlert() {
        driver.alert().acceptAlert();
        return this;
    }



    //validations
    @Step("Validate product details for {productName} with price {productPrice} and {description}")
    public ProductPage validateProductDetailsINProductPage(String productName, String productPrice,String description) {
        String actualProductName = driver.element().getText(ProductName);
        String actualProductPrice = driver.element().getText(ProductPrice);
        String actualDescription = driver.element().getText(ProductDescription);
        LogsManager.info("Validating product details for: " + actualProductName, " with price: " + actualProductPrice,"and description"+actualDescription);
        driver.validation().Equals(actualProductName, productName, "Product name does not match");
        driver.validation().Equals(actualProductPrice, productPrice, "Product price does not match");
        driver.validation().Equals(actualDescription, description, "Product description does not match");
        return this;
    }

    @Step("validate product added to cart in alert")
    public ProductPage validateItemAddedLabel(String expectedMessage) {
        String actualMSG= driver.alert().getAlertText();
        driver.validation().Equals(actualMSG, expectedMessage, "Alert message does not contain expected text");
        LogsManager.info("Validating alert message: " + actualMSG);
        return this;
    }
}
