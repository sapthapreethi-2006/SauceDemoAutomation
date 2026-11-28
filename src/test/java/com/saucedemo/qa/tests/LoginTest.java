
package com.saucedemo.qa.tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.saucedemo.qa.base.BaseTest;
import com.saucedemo.qa.pages.LoginPage;

public class LoginTest extends BaseTest {

    @Test
    public void validLoginTest() {

        LoginPage loginPage = new LoginPage(driver);

        loginPage.login("problem_user", "secret_sauce");

        Assert.assertTrue(
            driver.getCurrentUrl().contains("inventory.html"),
            "Login failed - Products page not displayed"
        );
    }

    @Test
    public void invalidLoginTest() {

        LoginPage loginPage = new LoginPage(driver);

        loginPage.login("problem_user", "wrong_password");

        String error = loginPage.getErrorMessage();

        Assert.assertTrue(
            error.contains("Username and password do not match"),
            "Expected error message not displayed"
        );
    }
}
