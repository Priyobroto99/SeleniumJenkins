package com.nopcommerce.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class CheckoutPage extends BasePage {

    @FindBy(css = ".checkout-as-guest-button")
    private WebElement guestCheckoutButton;

    @FindBy(id = "BillingNewAddress_FirstName")
    private WebElement firstName;

    @FindBy(id = "BillingNewAddress_LastName")
    private WebElement lastName;

    @FindBy(id = "BillingNewAddress_Email")
    private WebElement email;

    @FindBy(id = "BillingNewAddress_City")
    private WebElement city;

    @FindBy(id = "BillingNewAddress_Address1")
    private WebElement address1;

    @FindBy(id = "BillingNewAddress_ZipPostalCode")
    private WebElement zipCode;

    @FindBy(id = "BillingNewAddress_PhoneNumber")
    private WebElement phoneNumber;

    @FindBy(css = "#billing-buttons-container .new-address-next-step-button")
    private WebElement billingNextBtn;

    @FindBy(css = ".shipping-method-next-step-button")
    private WebElement shippingNextBtn;

    @FindBy(css = ".payment-method-next-step-button")
    private WebElement paymentNextBtn;

    @FindBy(css = ".payment-info-next-step-button")
    private WebElement paymentInfoNextBtn;

    @FindBy(css = ".confirm-order-next-step-button")
    private WebElement confirmOrderBtn;

    @FindBy(css = ".title strong")
    private WebElement orderConfirmationText;

    public CheckoutPage(WebDriver driver) {
        super(driver);
    }

    public void clickGuestCheckout() {
        clickElement(guestCheckoutButton);
    }

    public void fillBillingAddress(String fName, String lName, String mail, String cityStr, String add1, String zip, String phone) {
        enterText(firstName, fName);
        enterText(lastName, lName);
        enterText(email, mail);
        enterText(city, cityStr);
        enterText(address1, add1);
        enterText(zipCode, zip);
        enterText(phoneNumber, phone);
        clickElement(billingNextBtn);
    }

    public void confirmStepsAndPlaceOrder() {
        clickElement(shippingNextBtn);
        clickElement(paymentNextBtn);
        clickElement(paymentInfoNextBtn);
        clickElement(confirmOrderBtn);
    }

    public boolean isOrderPlaced() {
        return isElementDisplayed(orderConfirmationText) && orderConfirmationText.getText().contains("Your order has been successfully processed");
    }
}
