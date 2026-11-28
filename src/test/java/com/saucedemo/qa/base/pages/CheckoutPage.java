package com.saucedemo.qa.pages;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class CheckoutPage {
    WebDriver driver;
    WebDriverWait wait;

    By firstName = By.id("first-name");
    By lastName = By.id("last-name");
    By postalCode = By.id("postal-code");
    By continueButton = By.id("continue");
    By finishButton = By.id("finish");
    By pageTitle = By.className("title");
    By confirmationMessage = By.className("complete-header");
    By errorMessage = By.cssSelector("[data-test='error']");

    public CheckoutPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public void enterDetails(String first, String last, String zip) {
        setReactInput(firstName, first);
        setReactInput(lastName, last);
        setReactInput(postalCode, zip);
    }

    private void setReactInput(By locator, String value) {
        WebElement el = wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
        String script =
            "var el = arguments[0];" +
            "var lastValue = el.value;" +
            "el.value = arguments[1];" +
            "var event = new Event('input', { bubbles: true });" +
            "var tracker = el._valueTracker;" +
            "if (tracker) { tracker.setValue(lastValue); }" +
            "el.dispatchEvent(event);";
        ((JavascriptExecutor) driver).executeScript(script, el, value);
    }

    public String getFirstNameValue() {
        return driver.findElement(firstName).getAttribute("value");
    }

    public String getLastNameValue() {
        return driver.findElement(lastName).getAttribute("value");
    }

    public String getPostalCodeValue() {
        return driver.findElement(postalCode).getAttribute("value");
    }

    public void clickContinue() {
        WebElement btn = wait.until(ExpectedConditions.elementToBeClickable(continueButton));
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", btn);
    }

    public String getPageTitle() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(pageTitle)).getText();
    }

    public boolean hasErrorMessage() {
        return !driver.findElements(errorMessage).isEmpty();
    }

    public String getErrorMessage() {
        return driver.findElement(errorMessage).getText();
    }

    public void clickFinish() {
        WebElement btn = wait.until(ExpectedConditions.elementToBeClickable(finishButton));
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", btn);
    }

    public String getConfirmationMessage() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(confirmationMessage)).getText();
    }
}