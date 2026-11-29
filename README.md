# SauceDemo – Manual & Automation Testing Project

A comprehensive Software Quality Assurance (QA) project focused on testing the functionality, reliability, and usability of the [SauceDemo E-commerce Web Application](https://www.saucedemo.com/).

This project demonstrates practical experience in **Manual Testing and Automation Testing**, including test planning, test case design, test execution, defect identification, bug reporting, requirements traceability, and UI test automation.

## Project Overview

| Category              | Details                      |
| --------------------- | ---------------------------- |
| Application           | SauceDemo E-commerce Website |
| Testing Approach      | Manual & Automation Testing  |
| Manual Test Cases     | 59 executed                  |
| Automation Test Cases | 19                           |
| Automation Tool       | Selenium WebDriver           |
| Programming Language  | Java                         |
| Test Framework        | TestNG                       |
| Build Tool            | Maven                        |
| Design Pattern        | Page Object Model (POM)      |
| Version Control       | Git & GitHub                 |

## 1. Manual Testing

Performed manual functional testing of the SauceDemo application by designing and executing 59 test cases across different application modules.

### Testing Activities

- Analyzed application functionality and identified test scenarios.
- Designed and executed positive and negative test cases.
- Tested Login, Products, Product Details, Cart, and Checkout modules.
- Identified functional defects and documented reproduction steps.
- Prepared a Requirements Traceability Matrix (RTM).
- Maintained test execution results and screenshot evidence.

### Manual Testing Deliverables

| Document                | Description                             |
| ----------------------- | --------------------------------------- |
| Ecommerce Test Plan     | Testing scope, objectives, and approach |
| Ecommerce Test Cases    | 59 documented test cases                |
| Test Data               | Input data used during test execution   |
| RTM                     | Requirements-to-test-case mapping       |
| Bug Report              | Identified defects with evidence        |
| Execution Report        | Detailed test execution results         |
| Final Execution Summary | Overall manual testing summary          |
| Test Evidence           | Screenshots supporting reported defects |

## 2. Automation Testing

Developed a Java-based UI automation framework using Selenium WebDriver, TestNG, and Maven, following the Page Object Model (POM) design pattern.

### Tech Stack

- **Language:** Java
- **Automation Tool:** Selenium WebDriver 4.27.0
- **Test Framework:** TestNG
- **Build Tool:** Maven
- **Design Pattern:** Page Object Model (POM)

### Automation Test Coverage

- Login Testing
- Product Testing
- Product Details Testing
- Cart Testing
- Checkout Testing

### Framework Features

- Reusable Page Object classes
- WebDriver setup and teardown
- TestNG-based test execution
- Automated failure screenshot capture
- Maven dependency and build management

## 3. Recorded Automation Test Results

| Metric           | Result |
| ---------------- | -----: |
| Total Test Cases |     19 |
| Passed           |     15 |
| Failed           |      4 |
| Skipped          |      0 |
| Pass Percentage  | 78.95% |

The four failures in the recorded execution were associated with Product Details testing, involving product navigation and price consistency. These failures were retained for investigation without removing or weakening assertions.

## 4. Project Structure

```text
SauceDemoAutomation/
│
├── Manual_Testing/
│   ├── Test_Evidence/
│   │   ├── BUG-001.png.png
│   │   ├── BUG-002.png.png
│   │   ├── BUG-003_1.png.png
│   │   ├── BUG-003_2.png.png
│   │   ├── BUG-005_1.png.png
│   │   ├── BUG-005_2.png.png
│   │   ├── BUG-006.png.png
│   │   ├── BUG-007_1.png
│   │   ├── BUG-007_2.png
│   │   └── BUG-008.png
│   │
│   ├── Ecommerce_Bug_Report_v1.4_Final_With_Evidence.xlsx
│   ├── Ecommerce_Final_Test_Execution_Summary_v1.2.xlsx
│   ├── Ecommerce_Requirements_Traceability_Matrix_v1.0.xlsx
│   ├── Ecommerce_Test_Cases_v1.0 (1).xlsx
│   ├── Ecommerce_Test_Data_v1.0 (1).xlsx
│   ├── Ecommerce_Test_Execution_Report_v3.0.xlsx
│   ├── Ecommerce_Test_Plan_v1.1.xlsx
│   └── README.md
│
├── docs/
│   ├── Automation_Test_Execution_Summary.xlsx
│   ├── Ecommerce_Test_Plan_v1.1.xlsx
│   └── Final_Bug_Report.xlsx
│
├── src/
│   ├── main/
│   │   └── java/com/saucedemo/qa/
│   │       └── App.java
│   │
│   └── test/
│       └── java/com/saucedemo/qa/
│           ├── base/
│           │   └── BaseTest.java
│           ├── pages/
│           │   ├── CartPage.java
│           │   ├── CheckoutPage.java
│           │   ├── LoginPage.java
│           │   └── ProductsPage.java
│           └── tests/
│               ├── CartTest.java
│               ├── CheckoutTest.java
│               ├── LoginTest.java
│               ├── ProductDetailsTest.java
│               └── ProductTest.java
│
├── testng.xml
├── .gitignore
├── README.md
└── pom.xml
```

## 5. How to Run Automation Tests

### Prerequisites

- Java JDK
- Apache Maven
- Google Chrome
- Eclipse or Visual Studio Code

### Execution Command

Open the project directory in a terminal and execute:

```bash
mvn clean test
```

## 6. Skills Demonstrated

- Manual Software Testing
- Functional Testing
- Positive and Negative Testing
- Test Scenario and Test Case Design
- Test Data Preparation
- Requirements Traceability
- Defect Identification and Bug Reporting
- Selenium WebDriver
- Java Programming
- TestNG
- Maven
- Page Object Model (POM)
- Test Execution and Result Analysis
- Git and GitHub

## 7. Project Repository

**GitHub:** [https://github.com/sapthapreethi-2006/SauceDemoAutomation](https://github.com/sapthapreethi-2006/SauceDemoAutomation)

This project demonstrates an end-to-end QA workflow combining structured manual testing documentation with a maintainable Selenium automation framework.
