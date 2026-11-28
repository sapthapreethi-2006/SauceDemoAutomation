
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
}
