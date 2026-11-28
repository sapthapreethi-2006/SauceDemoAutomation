
package com.saucedemo.qa.tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.saucedemo.qa.base.BaseTest;
import com.saucedemo.qa.pages.CartPage;
import com.saucedemo.qa.pages.CheckoutPage;
import com.saucedemo.qa.pages.LoginPage;
import com.saucedemo.qa.pages.ProductsPage;

public class CheckoutTest extends BaseTest {

    @Test
    public void verifyCompleteOrder() {

        LoginPage login = new LoginPage(driver);
        login.login("standard_user", "secret_sauce");

        ProductsPage products = new ProductsPage(driver);
        products.addBackpackToCart();
        products.openCart();

        CartPage cart = new CartPage(driver);
        cart.clickCheckout();

        CheckoutPage checkout = new CheckoutPage(driver);

        checkout.enterDetails("Preethi", "Saptha", "639001");

        System.out.println("First Name: " + checkout.getFirstNameValue());
        System.out.println("Last Name: " + checkout.getLastNameValue());
        System.out.println("Postal Code: " + checkout.getPostalCodeValue());

        checkout.clickContinue();

        System.out.println("Current URL: " + driver.getCurrentUrl());

        if (checkout.hasErrorMessage()) {
            System.out.println("Checkout Error: " + checkout.getErrorMessage());
        }

        System.out.println("Current Page: " + checkout.getPageTitle());

        Assert.assertEquals(
            checkout.getPageTitle(),
            "Checkout: Overview",
            "Checkout did not navigate to Overview"
        );

        checkout.clickFinish();

        Assert.assertEquals(
            checkout.getConfirmationMessage(),
            "Thank you for your order!"
        );
    }
}
