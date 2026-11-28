
# SauceDemo QA Automation Framework

End-to-end UI test automation framework for [SauceDemo](https://www.saucedemo.com/) built using Java, Selenium WebDriver, TestNG, and Maven, following the Page Object Model (POM) design pattern.

## Tech Stack

- **Language:** Java 21
- **Automation Tool:** Selenium WebDriver 4.27.0
- **Test Framework:** TestNG
- **Build Tool:** Maven
- **Design Pattern:** Page Object Model (POM)

## Project Structure

```text
SauceDemoAutomation/
|-- pom.xml
|-- README.md
|-- .gitignore
|-- screenshots/
`-- src/
    `-- test/
        `-- java/
            `-- com/saucedemo/qa/
                |-- base/
                |   |-- BaseTest.java
                |   `-- pages/
                |       |-- LoginPage.java
                |       |-- ProductsPage.java
                |       |-- CartPage.java
                |       `-- CheckoutPage.java
                `-- tests/
                    |-- LoginTest.java
                    |-- ProductTest.java
                    |-- ProductDetailsTest.java
                    |-- CartTest.java
                    `-- CheckoutTest.java
```

## Test Execution

Run all automation tests using:

```bash
mvn clean test
```

## Latest Test Execution Results

| Metric | Result |
|---|---:|
| Total Test Cases | 19 |
| Passed | 15 |
| Failed | 4 |
| Skipped | 0 |
| Pass Percentage | 78.95% |

## Failure Observations

Four test failures were recorded in `ProductDetailsTest` involving product detail navigation and price consistency.

These failures are retained for further investigation. Assertions have not been removed or weakened.

## Screenshots

Screenshots are captured automatically when tests fail and saved in the `screenshots/` directory.

## Project Highlights

- Page Object Model implementation
- Reusable page classes and test methods
- WebDriver setup and teardown
- Automated failure screenshot capture
- TestNG-based test execution
- Maven build and dependency management
