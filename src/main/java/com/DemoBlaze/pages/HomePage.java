package com.DemoBlaze.pages;

import com.DemoBlaze.drivers.GUIDriver;
import com.DemoBlaze.pages.components.NavigationBarComponent;
import com.DemoBlaze.utils.dataReader.PropertyReader;
import com.DemoBlaze.utils.logs.LogsManager;
import io.qameta.allure.Step;
import org.openqa.selenium.By;

public class HomePage {
    private final GUIDriver driver;
    public NavigationBarComponent navigationBar;

    public HomePage(GUIDriver driver) {
        this.driver = driver;
        this.navigationBar = new NavigationBarComponent(driver);
    }

    //variables
    private static final String productPage = "/index.html";

    //locators
    private final By categories = By.xpath("//div[@class='list-group']//a[@id='cat']");
    private final By phones = By.xpath("//div[@class='list-group']//a[2]");
    private final By laptops = By.xpath("//div[@class='list-group']//a[3]");
    private final By monitors = By.xpath("//div[@class='list-group']//a[4]");


    //dynamic locators
    private By productName(String productName) {
        return By.xpath("//div[@class='card-block']//a[text()='"+productName+"']");
    }

    private By productPrice(String productName) {
        return By.xpath("//div[@class='card-block'][./h4/a[text()='"+productName+"']]//h5");
    }

    private By description(String productName) {
        return By.xpath("//div[@class='card-block'][./h4/a[text()='"+productName+"']]//p[@id='article']");
    }



    //actions
    @Step("Navigate to Products Page")
    public HomePage navigate() {
        driver.browser().navigateTo(PropertyReader.getProperty("baseUrlWeb") + productPage);
        return this;
    }





    @Step("Click on View product: {productName}")
    public ProductPage clickOnProduct(String productName) {
        driver.element().click(productName(productName));
        return new ProductPage(driver);
    }





    //validations
    @Step("Validate product details for {productName} with price {productPrice} and {description}")
    public HomePage validateProductDetails(String productName, String productPrice,String description) {
        String actualProductName = driver.element().getText(productName(productName));
        String actualProductPrice = driver.element().getText(this.productPrice(productName));
        String actualDescription = driver.element().getText(this.description(productName));
        LogsManager.info("Validating product details for: " + actualProductName, " with price: " + actualProductPrice,"and description"+actualDescription);
        driver.validation().Equals(actualProductName, productName, "Product name does not match");
        driver.validation().Equals(actualProductPrice, productPrice, "Product price does not match");
        driver.validation().Equals(actualDescription, description, "Product description does not match");
        return this;
    }



}
