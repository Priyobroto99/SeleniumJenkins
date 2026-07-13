package com.nopcommerce.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class RegisterPage extends BasePage {

    @FindBy(id = "gender-male")
    private WebElement genderMaleRadio;

    @FindBy(id = "FirstName")
    private WebElement firstNameInput;

    @FindBy(id = "LastName")
    private WebElement lastNameInput;

    @FindBy(id = "Email")
    private WebElement emailInput;

    @FindBy(id = "Password")
    private WebElement passwordInput;

    @FindBy(id = "ConfirmPassword")
    private WebElement confirmPasswordInput;

    @FindBy(id = "register-button")
    private WebElement registerButton;

    @FindBy(css = ".result")
    private WebElement successMessage;

    public RegisterPage(WebDriver driver) {
        super(driver);
    }

    public void registerUser(String firstName, String lastName, String email, String password) {
        clickElement(genderMaleRadio);
        enterText(firstNameInput, firstName);
        enterText(lastNameInput, lastName);
        enterText(emailInput, email);
        enterText(passwordInput, password);
        enterText(confirmPasswordInput, password);
        clickElement(registerButton);
    }

    public boolean isRegistrationSuccessful() {
        return isElementDisplayed(successMessage);
    }
}
