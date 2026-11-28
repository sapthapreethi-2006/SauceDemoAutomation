# SauceDemo QA Automation Framework

End-to-end UI test automation framework for [SauceDemo](https://www.saucedemo.com/) built using **Java**, **Selenium WebDriver**, **TestNG**, and **Maven** following the **Page Object Model (POM)** design pattern.

## Tech Stack
- **Language:** Java 21
- **Automation Tool:** Selenium WebDriver 4
- **Test Framework:** TestNG
- **Build Tool:** Maven
- **Design Pattern:** Page Object Model (POM)

## Project Structure
```text
SauceDemoAutomation/
├── pom.xml
├── testng.xml
├── screenshots/                  # Failure screenshots
└── src/test/java/com/saucedemo/qa/
    ├── base/
    │   └── BaseTest.java         # WebDriver setup, teardown & failure screenshots
    ├── pages/
    │   ├── LoginPage.java
    │   ├── ProductsPage.java
    │   ├── CartPage.java
    │   └── CheckoutPage.java
    └── tests/
        ├── LoginTest.java
        ├── ProductTest.java
        ├── CartTest.java
        └── CheckoutTest.java