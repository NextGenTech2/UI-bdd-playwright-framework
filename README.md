# UI Automation Framework

This is a robust and scalable UI automation framework built on a modern technology stack, designed for efficient and reliable end-to-end testing of web applications. It leverages a Behavior-Driven Development (BDD) approach with Cucumber, powered by Playwright for browser automation, and orchestrated by TestNG for flexible test execution and reporting.

## Table of Contents
- [Key Features](#key-features)
- [Benefits](#benefits)
- [Why Choose This Framework?](#why-choose-this-framework)
- [Getting Started](#getting-started)
  - [Prerequisites](#prerequisites)
  - [Cloning the Repository](#cloning-the-repository)
  - [Installing Dependencies](#installing-dependencies)
  - [Running Tests](#running-tests)
  - [Generating and Viewing Reports](#generating-and-viewing-reports)
- [Framework Structure](#framework-structure)
- [Contributing](#contributing)
- [License](#license)

## Key Features

*   **Behavior-Driven Development (BDD):** Utilizes **Cucumber** to write human-readable test scenarios in Gherkin syntax, fostering collaboration between technical and non-technical team members.
*   **Data-Driven Testing (DDT):** Effortlessly run scenarios with multiple datasets using Cucumber's `Scenario Outline` and `Examples` tables.
*   **High-Performance UI Automation:** Employs **Playwright** for fast, reliable, and cross-browser automation. Playwright's auto-waiting capabilities significantly reduce test flakiness.
*   **Cross-Browser Parallel Execution:** Integrated with **TestNG** and configured via `testng.xml` to seamlessly run your test suite simultaneously across Chromium, Firefox, and WebKit.
*   **Advanced Failure Analysis:** Automatically captures full-page screenshots, **video recordings**, Playwright traces, and **browser console logs** on test failure, attaching them directly to the Allure report.
*   **Automated Retries:** Utilizes a custom TestNG `IRetryAnalyzer` to automatically retry flaky tests, with a configurable retry count.
*   **Dependency Injection:** Uses **PicoContainer** to manage and inject dependencies (like `TestContext` and Page Objects) into step definitions, promoting clean and maintainable code.
*   **Rich & Interactive Reporting:** Generates detailed and visually appealing test reports using **Allure Report**, providing comprehensive insights into test execution, steps, and failures. Standard Cucumber HTML and JSON reports are also available.
*   **Page Object Model (POM):** Implements the POM design pattern for organizing UI elements and interactions, enhancing code reusability and maintainability.
*   **Accessibility Testing:** Natively integrated with **Axe-Core** to perform WCAG compliance audits directly within your Playwright tests.
*   **Configurable Environment:** Supports easy configuration of base URLs and other environment-specific settings via `ConfigManager`.
*   **Robust Assertions:** Leverages **TestNG Assertions** for verifying test outcomes, with **AssertJ** available for more fluent and readable assertions.
*   **Utility Functions:** Includes common utility methods for waiting (e.g., `WaitUtils.waitForNetworkIdle()`) and other common automation tasks.
*   **Logging:** Integrated with **Logback** for flexible and comprehensive logging, aiding in debugging and traceability.

## Benefits

*   **Improved Collaboration:** BDD feature files serve as living documentation, easily understood by all stakeholders.
*   **Reduced Flakiness:** Playwright's modern architecture and auto-waiting mechanisms lead to more stable and reliable tests.
*   **Faster Feedback:** Thread-level browser caching combined with parallel execution drastically reduces overall test suite execution time.
*   **High Maintainability:** Well-structured code with POM and DI makes tests easy to update and extend.
*   **DRY (Don't Repeat Yourself):** A robust set of parameterized generic `CommonSteps` minimizes the need for custom Java code when writing new tests.
*   **Comprehensive Insights:** Allure reports provide deep analytics, including test history, defects, and execution trends.
*   **Scalability:** Designed to efficiently handle a growing number of test cases and complex scenarios.
*   **Cross-Browser Compatibility:** Playwright supports testing across Chromium, Firefox, and WebKit (Safari) with a single API.

## Why Choose This Framework?

This framework stands out due to its combination of modern, industry-leading tools that work seamlessly together:

*   **Modern Technology Stack:** It utilizes the latest versions of Playwright, Cucumber, TestNG, and Allure, ensuring access to the newest features, performance improvements, and community support.
*   **Developer-Friendly:** Built with Java and Maven, it provides a familiar and efficient development experience for Java developers, enhanced by Lombok for reducing boilerplate code.
*   **Integrated Ecosystem:** The chosen tools are highly complementary, creating a powerful and cohesive testing ecosystem that addresses common challenges in UI automation.
*   **Focus on Stability and Efficiency:** From Playwright's robust locators to TestNG's parallel execution, every component is selected to maximize test stability and minimize execution time.

## Getting Started

### Prerequisites
Before you begin, ensure you have the following installed:
*   **Java Development Kit (JDK) 17 or higher**
*   **Apache Maven 3.6.0 or higher**
*   **Git**

### Cloning the Repository
```bash
git clone <repository_url>
cd ui-automation-framework
```

### Installing Dependencies
Navigate to the project root directory and run the Maven command to download all necessary dependencies, including Playwright browser binaries.
```bash
mvn clean install
```

### Running Tests
Tests can be executed via Maven. You can run all tests, specific feature files, or scenarios tagged with specific annotations.

*   **Run all tests:**
    ```bash
    mvn test
    ```
*   **Run a specific feature file (e.g., `forms.feature`):**
    You can either modify the `features` attribute in `src/test/java/com/ui/framework/runners/TestRunner.java` or pass it via Maven command:
    ```bash
    mvn test -Dcucumber.features="src/test/resources/features/forms.feature"
    ```
*   **Run scenarios with a specific tag (e.g., `@TC01`):**
    You can modify the `tags` attribute in `src/test/java/com/ui/framework/runners/TestRunner.java` or pass it via Maven command:
    ```bash
    mvn test -Dcucumber.filter.tags="@TC01"
    ```
    For multiple tags (OR condition): `mvn test -Dcucumber.filter.tags="@TC01 or @TC02"`
    For multiple tags (AND condition): `mvn test -Dcucumber.filter.tags="@TC01 and @TC02"`
    To exclude tags: `mvn test -Dcucumber.filter.tags="not @WIP"`

### Generating and Viewing Reports
After running your tests, reports will be generated in the `target/cucumber-reports` and `target/allure-results` directories.

*   **Cucumber HTML Report:**
    Open `target/cucumber-reports/cucumber-report.html` in your web browser.

*   **Allure Report:**
    To generate and serve the interactive Allure report, run the following command from the project root:
    ```bash
    mvn allure:serve
    ```
    This will open the Allure report in your default web browser.

## Framework Structure

The project follows a standard Maven and Cucumber project structure:

*   `src/main/java`: Contains application-specific code (if any, typically empty for test frameworks).
*   `src/test/java/com/ui/framework/`:
    *   `config/`: Configuration management classes (e.g., `ConfigManager`).
    *   `context/`: Classes for managing and sharing test context (e.g., `TestContext`).
    *   `hooks/`: Cucumber hooks for setup/teardown.
    *   `pages/`: Page Object Model (POM) classes, representing web pages and their elements.
    *   `runners/`: TestNG Cucumber runner classes (e.g., `TestRunner.java`).
    *   `steps/`: Cucumber Step Definition classes, linking Gherkin steps to Java code.
    *   `utils/`: Utility classes for common tasks (e.g., `WaitUtils`).
*   `src/test/resources/features/`: Gherkin feature files (`.feature`).
*   `pom.xml`: Maven Project Object Model file, managing dependencies and build lifecycle.
*   `target/`: Directory for compiled classes, test results, and reports.

## Contributing

Contributions are welcome! Please follow standard Git practices for branching, committing, and pull requests.
