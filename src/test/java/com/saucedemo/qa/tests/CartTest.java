
package com.saucedemo.qa.tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.saucedemo.qa.base.BaseTest;
import com.saucedemo.qa.pages.CartPage;
import com.saucedemo.qa.pages.LoginPage;
import com.saucedemo.qa.pages.ProductsPage;

public class CartTest extends BaseTest {

    @Test
    public void verifyAddToCart() {

        LoginPage login = new LoginPage(driver);
        login.login("problem_user", "secret_sauce");

        ProductsPage products = new ProductsPage(driver);

        products.addBackpackToCart();

        Assert.assertEquals(products.getCartBadgeCount(), "1");

        products.openCart();

        CartPage cart = new CartPage(driver);

        Assert.assertEquals(cart.getCartTitle(), "Your Cart");
        Assert.assertEquals(cart.getCartItemCount(), 1);
        Assert.assertEquals(
            cart.getProductName(),
            "Sauce Labs Backpack"
        );
    }
}
