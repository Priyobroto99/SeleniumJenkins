package com.nopcommerce.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class ProductPage extends BasePage {

    @FindBy(css = ".product-item:first-child h2 a")
    private WebElement firstProductLink;

    @FindBy(css = "button.add-to-cart-button")
    private WebElement addToCartButton;

    @FindBy(css = ".content")
    private WebElement notificationSuccess;

    @FindBy(css = ".cart-label")
    private WebElement shoppingCartLink;

    public ProductPage(WebDriver driver) {
        super(driver);
    }

    public void clickFirstProduct() {
        clickElement(firstProductLink);
    }

    public void addToCart() {
        clickElement(addToCartButton);
    }

    public boolean isSuccessNotificationDisplayed() {
        return isElementDisplayed(notificationSuccess);
    }

    public void goToCart() {
        clickElement(shoppingCartLink);
    }
}
