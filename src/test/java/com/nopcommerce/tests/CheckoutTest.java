package com.nopcommerce.tests;

import com.nopcommerce.base.BaseTest;
import com.nopcommerce.pages.CartPage;
import com.nopcommerce.pages.CheckoutPage;
import com.nopcommerce.pages.HomePage;
import com.nopcommerce.pages.ProductPage;
import org.testng.Assert;
import org.testng.annotations.Test;

public class CheckoutTest extends BaseTest {

    @Test
    public void testGuestCheckoutFlow() {
        HomePage homePage = new HomePage(getDriver());
        homePage.searchForProduct("Apple");

        ProductPage productPage = new ProductPage(getDriver());
        productPage.clickFirstProduct();
        productPage.addToCart();
        productPage.goToCart();

        CartPage cartPage = new CartPage(getDriver());
        cartPage.proceedToCheckout();

        CheckoutPage checkoutPage = new CheckoutPage(getDriver());
        checkoutPage.clickGuestCheckout();
        checkoutPage.fillBillingAddress("John", "Doe", "testcheckout@demo.com", "New York", "123 Main St", "10001", "1234567890");
        checkoutPage.confirmStepsAndPlaceOrder();

        Assert.assertTrue(checkoutPage.isOrderPlaced(), "Order confirmation message was not displayed.");
    }
}
