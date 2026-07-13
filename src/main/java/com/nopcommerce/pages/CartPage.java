package com.nopcommerce.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class CartPage extends BasePage {

    @FindBy(css = ".qty-input")
    private WebElement quantityInput;

    @FindBy(id = "updatecart")
    private WebElement updateCartButton;

    @FindBy(css = ".remove-btn")
    private WebElement removeButton;

    @FindBy(id = "termsofservice")
    private WebElement termsCheckbox;

    @FindBy(id = "checkout")
    private WebElement checkoutButton;
    
    @FindBy(css = ".no-data")
    private WebElement emptyCartMessage;

    public CartPage(WebDriver driver) {
        super(driver);
    }

    public void updateQuantity(String qty) {
        enterText(quantityInput, qty);
        clickElement(updateCartButton);
    }

    public void removeItem() {
        clickElement(removeButton);
    }

    public void proceedToCheckout() {
        clickElement(termsCheckbox);
        clickElement(checkoutButton);
    }
    
    public boolean isCartEmpty() {
        return isElementDisplayed(emptyCartMessage);
    }
}
