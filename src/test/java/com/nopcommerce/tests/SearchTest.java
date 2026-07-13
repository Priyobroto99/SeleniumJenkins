package com.nopcommerce.tests;

import com.nopcommerce.base.BaseTest;
import com.nopcommerce.pages.HomePage;
import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.Test;

public class SearchTest extends BaseTest {

    @Test
    public void testProductSearch() {
        HomePage homePage = new HomePage(getDriver());
        String product = "Laptop";
        homePage.searchForProduct(product);

        // Simple validation that we reached the search results
        boolean isResultDisplayed = getDriver().findElements(By.cssSelector(".product-item")).size() > 0;
        Assert.assertTrue(isResultDisplayed, "No search results found for: " + product);
    }
}
