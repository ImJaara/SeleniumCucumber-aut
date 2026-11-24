# SELENIUM + CUCUMBER AUTOMATION FRAMEWORK

# Description

Test automation framework developed using Java, Selenium WebDriver, Cucumber BDD, JUnit 5, Gradle, and Extent Reports.

This project implements UI automation best practices using the Page Object Model (POM) design pattern, automatic evidence capture, detailed reporting, and a scalable architecture for functional testing.

# Technologies Used

* Java 21
* Selenium WebDriver 4
* Cucumber 7
* JUnit 5
* Gradle
* Extent Reports
* WebDriverManager

# Key Features

## Test Automation

* Web test automation using Selenium WebDriver.
* Behavior Driven Development (BDD) implementation using Cucumber.
* JUnit 5 integration.
* Page Object Model (POM) design pattern.
* Support for Cucumber Data Tables.
* Reusable and maintainable code.

## Reports and Test Evidence

* Automatic report generation using Extent Reports.
* Screenshot capture after each executed step.
* Automatic screenshot capture when a scenario fails.
* Identification of the exact step where an error occurs.
* Error message displayed within the report.
* Organized test evidence to facilitate result analysis.

## Framework Utilities

* Automatic driver management using WebDriverManager.
* Centralized browser initialization.
* Hooks for scenario setup and cleanup.
* Execution step tracking.
* Error handling to improve failure traceability.

# Project Structure

```text
src
├── test
│   ├── java
│   │   ├── saucedemo
│   │   │   ├── pages
│   │   │   ├── steps
│   │   │   └── runners
│   │   │
│   │   └── utils
│   │       ├── DriverManager
│   │       ├── Hooks
│   │       ├── StepTracker
│   │       ├── ErrorTracker
│   │       ├── StepListener
│   │       ├── ExtentManager
│   │       └── ExtentTestManager
│   │
│   └── resources
│       └── features
│
├── build.gradle
└── README.md
```

# Design Pattern

The framework uses the Page Object Model (POM) design pattern.

Benefits:

* Improved maintainability.
* Reduced code duplication.
* Clear separation between business logic and automation logic.
* Scalability for new test cases.
* Improved code readability.

# Test Execution

Run all tests:

```bash
gradlew test
```

Run scenarios by tag:

```java
@ConfigurationParameter(
    key = FILTER_TAGS_PROPERTY_NAME,
    value = "@Test01"
)
```

Then execute:

```bash
gradlew test
```

# Test Evidence Capture Strategy

## Step-by-Step Screenshot Capture

The framework automatically captures a screenshot after each executed step and attaches it to the report.

## Failure Screenshot Capture

When a scenario fails:

* A final screenshot is generated.
* The step that caused the failure is identified.
* The error message is recorded.
* The corresponding evidence is attached to the report.

Example:

❌ **Failed Scenario**

Step:

Then the user completes the checkout

Error:

expected: <A> but was: <B>

# Reports

After execution, an HTML report is automatically generated using Extent Reports.

Location:

```text
build/reports/ExtentReport.html
```

The report includes:

* Execution summary.
* Passed scenarios.
* Failed scenarios.
* Evidence for each step.
* Screenshots.
* Error messages.
* Execution times.

# Scenario Example

```gherkin
Feature: Purchase Flow

Scenario: Complete Purchase

Given the user opens the login page
When the user enters valid credentials
Then the user sees the inventory page
And the user adds products to the cart
And the user completes the checkout
```

# Gradle Commands

Clean the project:

```bash
gradlew clean
```

Run tests:

```bash
gradlew test
```

Build the project:

```bash
gradlew build
```

# Current Capabilities

* Web automation using Selenium.
* BDD testing with Cucumber.
* Test execution with JUnit 5.
* Extent Reports integration.
* Step-by-step test evidence.
* Automatic failure screenshots.
* Execution step tracking.
* Page Object Model implementation.
* Automatic driver management.
* Scalable architecture for new scenarios.

# Future Improvements

Potential framework extensions:

* Parallel execution.
* Cross-browser testing.
* Jenkins or GitHub Actions integration.
* Docker-based execution.
* Selenium Grid integration.
* API automation using REST Assured.
* Database validation.
* Advanced test data management.
* Environment-specific configuration (QA, UAT, Production).

# Author

Matías Solís

QA Automation Engineer

Technologies:

* Selenium WebDriver
* Java
* Cucumber
* JUnit 5
* REST Assured
* SQL
* Test Automation

# License

Project developed for educational purposes, knowledge demonstration, and professional test automation portfolio development.
