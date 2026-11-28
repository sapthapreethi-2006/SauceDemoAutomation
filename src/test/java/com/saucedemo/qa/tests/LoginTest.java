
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

    // TC-LOGIN-004
    @Test
    public void blankUsernameAndPasswordTest() {

        LoginPage loginPage = new LoginPage(driver);

        loginPage.clickLogin();

        String error = loginPage.getErrorMessage();

        Assert.assertTrue(
            error.contains("Username is required"),
            "Expected username required error not displayed"
        );
    }

    // TC-LOGIN-005
    @Test
    public void blankUsernameTest() {

        LoginPage loginPage = new LoginPage(driver);

        loginPage.enterPassword("secret_sauce");
        loginPage.clickLogin();

        String error = loginPage.getErrorMessage();

        Assert.assertTrue(
            error.contains("Username is required"),
            "Expected username required error not displayed"
        );
    }

    // TC-LOGIN-006
    @Test
    public void blankPasswordTest() {

        LoginPage loginPage = new LoginPage(driver);

        loginPage.enterUsername("standard_user");
        loginPage.clickLogin();

        String error = loginPage.getErrorMessage();

        Assert.assertTrue(
            error.contains("Password is required"),
            "Expected password required error not displayed"
        );
    }
    // TC-LOGIN-007
@Test
public void usernameWithSpacesTest() {

    LoginPage loginPage = new LoginPage(driver);

    loginPage.login(" standard_user ", "secret_sauce");

    String error = loginPage.getErrorMessage();

    Assert.assertTrue(
        error.contains("Username and password do not match"),
        "Expected invalid credentials error for username with spaces"
    );
}
// TC-LOGIN-008
@Test
public void logoutTest() {

    LoginPage loginPage = new LoginPage(driver);

    loginPage.login("standard_user", "secret_sauce");

    Assert.assertTrue(
        driver.getCurrentUrl().contains("inventory.html"),
        "Login failed"
    );

    driver.findElement(org.openqa.selenium.By.id("react-burger-menu-btn")).click();

    driver.findElement(org.openqa.selenium.By.id("logout_sidebar_link")).click();

    Assert.assertTrue(
        driver.getCurrentUrl().contains("saucedemo.com"),
        "Logout failed"
    );

    Assert.assertTrue(
        driver.findElement(org.openqa.selenium.By.id("login-button")).isDisplayed(),
        "Login page not displayed after logout"
    );
}
// TC-LOGIN-009
@Test
public void protectedPageAccessAfterLogoutTest() {

    LoginPage loginPage = new LoginPage(driver);

    loginPage.login("standard_user", "secret_sauce");

    driver.findElement(org.openqa.selenium.By.id("react-burger-menu-btn")).click();
    driver.findElement(org.openqa.selenium.By.id("logout_sidebar_link")).click();

    // Try accessing Products page directly after logout
    driver.get("https://www.saucedemo.com/inventory.html");

    Assert.assertTrue(
        driver.findElement(org.openqa.selenium.By.id("login-button")).isDisplayed(),
        "Protected Products page is accessible after logout"
    );

    Assert.assertFalse(
        driver.getCurrentUrl().contains("inventory.html"),
        "User was not redirected away from Products page"
    );
}
}
