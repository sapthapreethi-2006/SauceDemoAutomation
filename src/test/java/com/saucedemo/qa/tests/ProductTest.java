
package com.saucedemo.qa.tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.saucedemo.qa.base.BaseTest;
import com.saucedemo.qa.pages.LoginPage;
import com.saucedemo.qa.pages.ProductsPage;

public class ProductTest extends BaseTest {

    @Test
    public void verifyProductListing() {

        LoginPage login = new LoginPage(driver);
        login.login("problem_user", "secret_sauce");

        ProductsPage products = new ProductsPage(driver);

        Assert.assertEquals(products.getPageTitle(), "Products");
        Assert.assertEquals(products.getProductCount(), 6);
    }

    // TC-PROD-002
    @Test
    public void verifyProductCards() {

        LoginPage login = new LoginPage(driver);
        login.login("problem_user", "secret_sauce");

        ProductsPage products = new ProductsPage(driver);

        Assert.assertTrue(
            products.areAllProductCardsComplete(),
            "One or more product cards are missing required elements"
        );
    }

    // TC-PROD-003
    @Test
    public void verifyExpectedProducts() {

        LoginPage login = new LoginPage(driver);
        login.login("problem_user", "secret_sauce");

        ProductsPage products = new ProductsPage(driver);

        Assert.assertTrue(
            products.hasExpectedProducts(),
            "Expected product catalogue is incorrect"
        );
    }

    // TC-PROD-004
    @Test
    public void verifyProductListingScrolling() {

        LoginPage login = new LoginPage(driver);
        login.login("problem_user", "secret_sauce");

        ProductsPage products = new ProductsPage(driver);

        Assert.assertTrue(
            products.verifyScrolling(),
            "Last product is not visible after scrolling"
        );
    }

}
