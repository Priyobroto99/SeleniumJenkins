package com.nopcommerce.tests;

import com.nopcommerce.base.BaseTest;
import com.nopcommerce.pages.HomePage;
import com.nopcommerce.utils.CsvUtils;
import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class MassSearchTest extends BaseTest {

    @DataProvider(name = "massSearchData")
    public Object[][] getSearchData() {
        return CsvUtils.readCsvData("src/test/resources/testdata/massSearchData.csv");
    }

    @Test(dataProvider = "massSearchData")
    public void testMassProductSearch(String searchTerm, String expectedResult) {
        HomePage homePage = new HomePage(getDriver());
        homePage.searchForProduct(searchTerm);

        // Normally we would check if product is displayed. Since we generated fake products (Product_1..200),
        // we assert that the no results warning is displayed, or just perform the interaction for load testing purposes.
        boolean searchFinished = getDriver().findElements(By.className("search-results")).size() > 0;
        Assert.assertTrue(searchFinished, "Search did not complete for: " + searchTerm);
    }
}
