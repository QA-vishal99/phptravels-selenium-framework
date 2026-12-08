# PHPTravels Selenium Test Automation Framework

An end-to-end UI test automation framework built with **Java**, **Selenium WebDriver**, **TestNG**, and **Maven** following the **Page Object Model (POM)** design pattern for automating flight search and booking workflows on PHPTravels.

## Tech Stack
* **Language:** Java 17
* **Automation Tool:** Selenium WebDriver
* **Test Framework:** TestNG
* **Build & Dependency Management:** Maven
* **Reporting:** ExtentReports (with custom TestNG Listeners)
* **Design Pattern:** Page Object Model (POM)

## Project Structure
```text
phptravels-selenium-framework
├── src/main/java
│   └── pages/               # Page Object classes (BasePage, HomePage, SearchPage, etc.)
├── src/test/java
│   ├── configuration/       # ConfigReader, ExtentReportManager, TestListener
│   └── testCases/           # BaseTest and automated test suites (TestCase01 - TestCase15)
├── Resources/               # Configuration properties and test data
├── pom.xml                  # Maven dependencies and build plugins
└── testng.xml               # TestNG suite execution configuration
