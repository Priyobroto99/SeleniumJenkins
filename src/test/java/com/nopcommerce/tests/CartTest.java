package com.nopcommerce.tests;

import com.nopcommerce.base.BaseTest;
import com.nopcommerce.pages.CartPage;
import com.nopcommerce.pages.HomePage;
import com.nopcommerce.pages.ProductPage;
import org.testng.Assert;
import org.testng.annotations.Test;

public class CartTest extends BaseTest {

    @Test
    public void testAddToCartAndRemove() {
        HomePage homePage = new HomePage(getDriver());
        homePage.searchForProduct("Apple");

        ProductPage productPage = new ProductPage(getDriver());
        productPage.clickFirstProduct();
        productPage.addToCart();
        
        Assert.assertTrue(productPage.isSuccessNotificationDisplayed(), "Failed to add to cart.");

        productPage.goToCart();
        CartPage cartPage = new CartPage(getDriver());
        cartPage.removeItem();
        
        Assert.assertTrue(cartPage.isCartEmpty(), "Cart was not emptied successfully.");
    }
}
