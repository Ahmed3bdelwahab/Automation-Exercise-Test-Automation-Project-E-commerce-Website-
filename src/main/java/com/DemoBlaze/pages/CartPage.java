package com.DemoBlaze.pages;

import com.DemoBlaze.drivers.GUIDriver;
import com.DemoBlaze.utils.dataReader.PropertyReader;
import io.qameta.allure.Step;
import org.openqa.selenium.By;

public class CartPage {
    private GUIDriver driver;

    public CartPage(GUIDriver driver) {
        this.driver = driver;
    }

    //vars
    private String cartEndpoint = "/cart.html#";

    //locators

    private final By deviceName=By.xpath("//div[@class='table-responsive']//td[2]");
    private final By devicePrice=By.xpath("//div[@class='table-responsive']//td[3]");
    private final By deleteProduct=By.xpath("//*[@id=\"tbodyid\"]/tr/td[4]/a");
    //private final By totalPrice=By.xpath("//div[@class='panel panel-info']");
    private final By totalPrice = By.id("totalp");

    private final By placeOrder=By.xpath("//button[text()='Place Order']");

    private final By name=By.id("name");
    private final By country=By.id("country");
    private final By city=By.id("city");
    private final By creditCard=By.id("card");
    private final By month=By.id("month");
    private final By year=By.id("year");
    private final By purchaseButton=By.xpath("//button[text()='Purchase']");
    private final By purchaseDetails=By.xpath("//div[@class='sweet-alert  showSweetAlert visible']//h2");

    //actions
    @Step("Navigate To Cart Page")
    public CartPage navigate()
    {
        driver.browser().navigateTo(PropertyReader.getProperty("baseUrlWeb")+cartEndpoint);
        return this;
    }
    @Step("Click On Place Order Button To Checkout ")
    public CartPage clickOnPlaceOrderToCheckout()
    {
        driver.element().click(placeOrder);
        return this;
    }
    @Step("enter data to check out")
    public CartPage enterDataToCheckOut()
    {
        driver.element().click(placeOrder)
                .type(name,"test")
                .type(country,"test")
                .type(city,"test")
                .type(creditCard,"123456789")
                .type(month,"12")
                .type(year,"2025")
                .click(purchaseButton);
        return this;
    }
    //validations

    @Step("Verify Product Delete from cart")
    public CartPage verifyProductDeleteFromCart() {
        String actualProductPrice = driver.element().getText(devicePrice);
        String totalPriceBefore = driver.element().getText(totalPrice);

        double productPrice = Double.parseDouble(actualProductPrice.trim());
        double totalBefore = Double.parseDouble(totalPriceBefore.trim());
        double expectedNewTotal = totalBefore - productPrice;

        driver.element().click(deleteProduct);

        driver.validation().isElementNotVisible(deviceName);
        driver.validation().isElementNotVisible(devicePrice);

        // استخدم findElement من element() مش من driver مباشرة
        String newTotalText = driver.element().findElement(totalPrice).getText().trim();
        double actualNewTotal = newTotalText.isEmpty() ? 0.0 : Double.parseDouble(newTotalText);

        driver.validation().Equals(
                String.valueOf(actualNewTotal),
                String.valueOf(expectedNewTotal),
                "Product failed to remove"
        );

        return this;
    }


    @Step("Verify Product Details On Cart")
    public CartPage verifyProductDetailsOnCart (String productName, String productPrice, String productTotal)
    {
        String actualProductName = driver.element().getText(deviceName);
        String actualProductPrice = driver.element().getText(devicePrice);
        String actualProductTotalPrice = driver.element().getText(totalPrice);
        driver.validation().Equals(actualProductName,productName," Product Name is not matched");
        driver.validation().Equals(actualProductPrice,productPrice," Product Price is not matched");
        driver.validation().Equals(actualProductTotalPrice,productTotal," Product total price is not matched");
        return this;
    }


    @Step("verify failed purchase if data did not entered")
    public CartPage verifyFailedPurchaseIfDataDidNotEntered(String expectedMessage)
    {
        driver.element()
                .click(purchaseButton);
        String actualMessage = driver.alert().getAlertText();
        driver.validation().Equals(actualMessage,expectedMessage," Purchase failed");
        return this;
    }
    @Step("verify successfully purchase")
    public CartPage verifySuccessfullyPurchase(String expectedMessage)
    {
        String actualMessage = driver.element().getText(purchaseDetails);
        driver.validation().Equals(actualMessage,expectedMessage," Purchase failed");
        return this;
    }


}
