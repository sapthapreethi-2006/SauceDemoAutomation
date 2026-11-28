
package com.saucedemo.qa.tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.saucedemo.qa.base.BaseTest;
import com.saucedemo.qa.pages.LoginPage;
import com.saucedemo.qa.pages.ProductsPage;

public class ProductDetailsTest extends BaseTest {

    // TC-DETAIL-001
    @Test
    public void openDetailsByProductName() {

        LoginPage login = new LoginPage(driver);
        login.login("problem_user", "secret_sauce");

        ProductsPage products = new ProductsPage(driver);
        products.clickProductName("Sauce Labs Backpack");

        Assert.assertTrue(
            driver.getCurrentUrl().contains("inventory-item.html"),
            "Product details page did not open"
        );

        Assert.assertEquals(
            driver.findElement(org.openqa.selenium.By.className("inventory_details_name"))
                .getText(),
            "Sauce Labs Backpack"
        );
    }

    // TC-DETAIL-002
    @Test
    public void openDetailsByProductImage() {

        LoginPage login = new LoginPage(driver);
        login.login("problem_user", "secret_sauce");

        ProductsPage products = new ProductsPage(driver);
        products.clickProductImage("Sauce Labs Bike Light");

        Assert.assertEquals(
            driver.findElement(org.openqa.selenium.By.className("inventory_details_name"))
                .getText(),
            "Sauce Labs Bike Light"
        );
    }

    // TC-DETAIL-003
    @Test
    public void navigateBackToProducts() {

        LoginPage login = new LoginPage(driver);
        login.login("problem_user", "secret_sauce");

        ProductsPage products = new ProductsPage(driver);
        products.clickProductName("Sauce Labs Backpack");
        products.backToProducts();

        Assert.assertTrue(
            driver.getCurrentUrl().contains("inventory.html"),
            "Products page was not displayed"
        );
    }

    // TC-DETAIL-004
    @Test
    public void verifyProductDetailsConsistency() {

        LoginPage login = new LoginPage(driver);
        login.login("problem_user", "secret_sauce");

        ProductsPage products = new ProductsPage(driver);

        String listingPrice = driver.findElement(
            org.openqa.selenium.By.xpath(
                "//div[text()='Sauce Labs Fleece Jacket']/ancestor::div[@class='inventory_item']//div[@class='inventory_item_price']"
            )
        ).getText();

        products.clickProductName("Sauce Labs Fleece Jacket");

        String detailsPrice = products.getProductPrice();

        Assert.assertEquals(
            detailsPrice,
            listingPrice,
            "Product price does not match listing price"
        );

        Assert.assertEquals(
            driver.findElement(org.openqa.selenium.By.className("inventory_details_name"))
                .getText(),
            "Sauce Labs Fleece Jacket"
        );
    }

    // TC-DETAIL-005
@Test
public void verifyDetailsAddToCart() {

    LoginPage login = new LoginPage(driver);
    login.login("problem_user", "secret_sauce");

    ProductsPage products = new ProductsPage(driver);
    products.clickProductName("Sauce Labs Onesie");

    String actualProduct = driver.findElement(
        org.openqa.selenium.By.className("inventory_details_name")
    ).getText();

    Assert.assertEquals(
        actualProduct,
        "Sauce Labs Onesie",
        "Wrong product details page opened"
    );

    products.addDetailsProductToCart();

    Assert.assertEquals(
        products.getDetailsCartButtonText(),
        "Remove"
    );

    Assert.assertEquals(
        products.getCartBadgeCount(),
        "1"
    );
}
}
