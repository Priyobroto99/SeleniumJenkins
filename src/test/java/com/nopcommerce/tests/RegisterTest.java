package com.nopcommerce.tests;

import com.nopcommerce.base.BaseTest;
import com.nopcommerce.pages.HomePage;
import com.nopcommerce.pages.RegisterPage;
import org.testng.Assert;
import org.testng.annotations.Test;

public class RegisterTest extends BaseTest {

    @Test
    public void testUserRegistration() {
        HomePage homePage = new HomePage(getDriver());
        homePage.clickRegister();

        RegisterPage registerPage = new RegisterPage(getDriver());
        // Use a dynamic email to avoid "email already exists" conflicts
        String randomEmail = "testuser" + System.currentTimeMillis() + "@test.com";
        registerPage.registerUser("John", "Doe", randomEmail, "Password123!");

        Assert.assertTrue(registerPage.isRegistrationSuccessful(), "Registration failed or success message not found.");
    }
}
