# Amazon Automation Framework

> A Selenium WebDriver test automation framework for **Amazon India (amazon.in)** built with **Java**, **TestNG**, and the **Page Object Model (POM)** design pattern.

[![Java](https://img.shields.io/badge/Java-11-orange.svg)](https://adoptium.net/)
[![Selenium](https://img.shields.io/badge/Selenium-4.15.0-green.svg)](https://www.selenium.dev/)
[![TestNG](https://img.shields.io/badge/TestNG-7.7.0-red.svg)](https://testng.org/)
[![Maven](https://img.shields.io/badge/Maven-3.6%2B-blue.svg)](https://maven.apache.org/)

---

## Project Overview

This framework automates end-to-end testing of the Amazon India website.
It covers homepage validation, product search, result verification, product page navigation,
and product detail checks — all using a single browser session.

---

## Tech Stack

| Tool              | Version  | Purpose                        |
|-------------------|----------|-------------------------------|
| Java              | 11       | Programming language           |
| Selenium WebDriver| 4.15.0   | Browser automation             |
| TestNG            | 7.7.0    | Test framework and runner      |
| WebDriverManager  | 5.6.3    | Automatic ChromeDriver setup   |
| Apache Log4j2     | 2.20.0   | Test execution logging         |
| Maven             | 3.6+     | Build tool                     |
| GitHub Actions    | —        | CI/CD pipeline                 |

---

## Test Cases

| #  | Test Method              | Description                                      |
|----|--------------------------|--------------------------------------------------|
| 1  | `testHomePage`           | Verify Amazon homepage loads and search box shows|
| 2  | `testPageTitle`          | Verify page title contains "Amazon"              |
| 3  | `testCurrentUrl`         | Verify URL contains "amazon.in"                  |
| 4  | `testAmazonLogo`         | Verify Amazon logo is visible                    |
| 5  | `testSearchProduct`      | Search "laptop" and verify results page loads    |
| 6  | `testProductCount`       | Count products in search results (> 0)           |
| 7  | `testClickFirstProduct`  | Click first product and verify product page opens|
| 8  | `testVerifyProductDetails`| Verify product title and price are displayed     |

---

## Folder Structure

```
amazon-automation-framework/
├── .github/workflows/test.yml          # GitHub Actions CI/CD
├── src/
│   ├── main/java/com/automation/
│   │   ├── pages/
│   │   │   ├── BasePage.java           # Common utilities
│   │   │   ├── HomePage.java           # Amazon homepage actions
│   │   │   ├── SearchResultsPage.java  # Search results actions
│   │   │   └── ProductPage.java        # Product detail actions
│   │   └── utils/ConfigReader.java     # Reads config.properties
│   └── test/
│       ├── java/com/automation/tests/
│       │   ├── BaseTest.java           # Browser setup/teardown
│       │   └── AmazonTest.java         # 8 test cases
│       └── resources/
│           ├── config.properties
│           ├── testng.xml
│           └── log4j2.xml
├── pom.xml
└── README.md
```

---

## How to Run

```bash
# Clone and run
git clone <your-repo-url>
cd amazon-automation-framework
mvn test

# Run headless (no browser window)
mvn test -Dheadless=true
```

---

## Configuration

`src/test/resources/config.properties`

```properties
browser=chrome          # chrome | firefox | edge
base_url=https://www.amazon.in
implicit_wait=10
explicit_wait=15
```

---

*Built with Selenium WebDriver 4 · TestNG · Java 11 · Maven · GitHub Actions*
