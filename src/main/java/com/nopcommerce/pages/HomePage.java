package com.nopcommerce.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class HomePage extends BasePage {

    @FindBy(linkText = "Log in")
    private WebElement loginLink;

    @FindBy(linkText = "Register")
    private WebElement registerLink;

    @FindBy(id = "small-searchterms")
    private WebElement searchInput;

    @FindBy(css = "button.search-box-button")
    private WebElement searchButton;

    public HomePage(WebDriver driver) {
        super(driver);
    }

    public void clickLogin() {
        clickElement(loginLink);
    }
    
    public void clickRegister() {
        clickElement(registerLink);
    }

    public void searchForProduct(String productName) {
        enterText(searchInput, productName);
        clickElement(searchButton);
    }
}
