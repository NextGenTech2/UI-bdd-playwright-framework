# Framework Context & Changelog

This document tracks the major architectural enhancements and capabilities added to the UI Automation Framework.

## Architectural Optimizations
*   **Browser Instance Caching:** Optimized `PlaywrightFactory.java` to reuse a single `Browser` instance per thread rather than launching a new browser for every scenario. This drastically cuts down execution time. Isolated `BrowserContext` and `Page` objects are still created fresh per scenario for test safety.
*   **Generic Step Definitions (`CommonSteps.java`):** Extracted dozens of repetitive, hardcoded step definitions (such as URL navigation, key presses, viewport resizing, HTTP status checks, and text assertions) into a centralized, parameterized file. This enforces the DRY principle and allows QA engineers to write tests purely in Gherkin without writing new Java methods.
*   **Dynamic Configuration:** Upgraded `ConfigManager.java` to read properties from system variables, `qa.properties`, and `testng.xml` parameters, allowing dynamic control over browser selection, viewport sizes, and retry counts.

## Advanced Features & Integrations
*   **Accessibility (a11y) Testing:** 
    *   Integrated `axe-core/playwright`.
    *   Added generic Gherkin steps to perform WCAG compliance audits on any page.
    *   Added support for excluding specific known-issue elements via CSS selectors during audits.
*   **Cross-Browser Parallel Execution:** 
    *   Configured `testng.xml` to execute test suites in parallel across Chromium, Firefox, and WebKit.
    *   Updated the Maven `pom.xml` Surefire configuration to route through the TestNG suite XML.
*   **Automated Retries for Flaky Tests:**
    *   Implemented `IRetryAnalyzer` and an `IAnnotationTransformer`.
    *   TestNG automatically catches failing scenarios and safely retries them up to a dynamically configured `MAX_RETRY_COUNT`.

## Reporting & Debugging Enhancements (Allure & Cucumber)
*   **Video Recording:** Playwright Contexts are now configured to record video (`.webm`) by default. `Hooks.java` attaches the video directly to the Allure/Cucumber report exclusively on test failure and deletes it on success to save disk space.
*   **Browser Console Logs:** Added an `onConsoleMessage` listener to capture all JavaScript console events. These logs are compiled and injected into the test report on failure.
*   **Data-Driven Testing (DDT):** Enhanced BDD capability using Cucumber `Scenario Outline` and `Examples` tables for efficient iteration of data-heavy scenarios like login variations.

## Page Object & Locator Refinements
*   **Robust Link Locators:** Updated locators (e.g., `TabsWindowsPage.java`) to safely ignore visually hidden accessibility links (`.sr-only`) or non-navigable in-page anchors when performing actions like `Ctrl+Click`.
*   **Race Condition Fixes:** Transitioned away from brittle hardcoded thread sleeps toward Playwright's native polling, custom locators, and `waitForPopup()` configurations for robust multi-window testing.