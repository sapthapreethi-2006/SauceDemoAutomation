
package com.saucedemo.qa.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class ProductsPage {

    WebDriver driver;

    By pageTitle = By.className("title");
    By productItems = By.className("inventory_item");
    By backpackAddButton = By.id("add-to-cart-sauce-labs-backpack");
    By cartIcon = By.className("shopping_cart_link");
    By cartBadge = By.className("shopping_cart_badge");

    public ProductsPage(WebDriver driver) {
        this.driver = driver;
    }

    public String getPageTitle() {
        return driver.findElement(pageTitle).getText();
    }

    public int getProductCount() {
        return driver.findElements(productItems).size();
    }

    public void addBackpackToCart() {
        driver.findElement(backpackAddButton).click();
    }

    public String getCartBadgeCount() {
        return driver.findElement(cartBadge).getText();
    }

    public void openCart() {
        driver.findElement(cartIcon).click();
    }

    public boolean areAllProductCardsComplete() {
        java.util.List<org.openqa.selenium.WebElement> items =
            driver.findElements(productItems);

        for (org.openqa.selenium.WebElement item : items) {
            if (!item.findElement(By.className("inventory_item_img")).isDisplayed()
                || !item.findElement(By.className("inventory_item_name")).isDisplayed()
                || !item.findElement(By.className("inventory_item_price")).isDisplayed()
                || !item.findElement(By.tagName("button")).isDisplayed()) {
                return false;
            }
        }
        return items.size() == 6;
    }

    public boolean hasExpectedProducts() {

    String[] expectedProducts = {
        "Sauce Labs Backpack",
        "Sauce Labs Bike Light",
        "Sauce Labs Bolt T-Shirt",
        "Sauce Labs Fleece Jacket",
        "Sauce Labs Onesie",
        "Test.allTheThings() T-Shirt (Red)"
    };

    java.util.List<org.openqa.selenium.WebElement> actualProducts =
        driver.findElements(By.className("inventory_item_name"));

    if (actualProducts.size() != expectedProducts.length) {
        System.out.println("Actual product count: " + actualProducts.size());
        return false;
    }

    for (String expected : expectedProducts) {
        boolean found = false;

        for (org.openqa.selenium.WebElement actual : actualProducts) {
            if (actual.getText().trim().equals(expected)) {
                found = true;
                break;
            }
        }

        if (!found) {
            System.out.println("Missing product: " + expected);
            return false;
        }
    }

    return true;
}
    public boolean verifyScrolling() {
        org.openqa.selenium.JavascriptExecutor js =
            (org.openqa.selenium.JavascriptExecutor) driver;

        js.executeScript("window.scrollTo(0, document.body.scrollHeight)");

        boolean lastProductVisible =
            driver.findElements(productItems).get(5).isDisplayed();

        js.executeScript("window.scrollTo(0, 0)");

        return lastProductVisible;
    }
   public void clickProductName(String productName) {

    By product = By.cssSelector(
        "[data-test='inventory-item-name']"
    );

    org.openqa.selenium.support.ui.WebDriverWait wait =
        new org.openqa.selenium.support.ui.WebDriverWait(
            driver, java.time.Duration.ofSeconds(10)
        );

    wait.until(
        org.openqa.selenium.support.ui.ExpectedConditions
            .elementToBeClickable(
                By.xpath("//div[@data-test='inventory-item-name' and normalize-space()='"
                    + productName + "']")
            )
    ).click();
}

public void clickProductImage(String productName) {

    By imageLink = By.xpath(
        "//div[@data-test='inventory-item-name' and normalize-space()='"
        + productName
        + "']/ancestor::div[contains(@class,'inventory_item')]//a"
    );

    org.openqa.selenium.support.ui.WebDriverWait wait =
        new org.openqa.selenium.support.ui.WebDriverWait(
            driver, java.time.Duration.ofSeconds(10)
        );

    wait.until(
        org.openqa.selenium.support.ui.ExpectedConditions
            .elementToBeClickable(imageLink)
    ).click();
}
public String getProductPrice() {
    return driver.findElement(By.className("inventory_details_price")).getText();
}

public String getProductDescription() {
    return driver.findElement(By.className("inventory_details_desc")).getText();
}

public void backToProducts() {
    driver.findElement(By.id("back-to-products")).click();
}

public void addDetailsProductToCart() {
    driver.findElement(By.id("add-to-cart")).click();
}

public String getDetailsCartButtonText() {
    return driver.findElement(By.xpath(
        "//button[contains(@id,'remove-')]"
    )).getText();
}
}
