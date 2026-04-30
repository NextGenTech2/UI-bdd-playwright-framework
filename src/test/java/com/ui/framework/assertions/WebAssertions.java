package com.ui.framework.assertions;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

/**
 * Centralized utility for Playwright Web-First Assertions.
 * These methods automatically wait for the expected condition (auto-wait).
 */
public class WebAssertions {

    /**
     * Asserts that the given locator is visible on the page.
     */
    public static void assertElementVisible(Locator locator) {
        assertThat(locator).isVisible();
    }

    /**
     * Asserts that the given locator is hidden or not present.
     */
    public static void assertElementHidden(Locator locator) {
        assertThat(locator).isHidden();
    }

    /**
     * Asserts that the element has the exact text expected.
     */
    public static void assertElementHasText(Locator locator, String expectedText) {
        assertThat(locator).hasText(expectedText);
    }

    /**
     * Asserts that the element contains a substring of the expected text.
     */
    public static void assertElementContainsText(Locator locator, String expectedSubstring) {
        assertThat(locator).containsText(expectedSubstring);
    }

    /**
     * Asserts the current page title.
     */
    public static void assertPageTitle(Page page, String expectedTitle) {
        assertThat(page).hasTitle(expectedTitle);
    }

    public static void assertPageUrl(Page page, String expectedUrl) {
        assertThat(page).hasURL(expectedUrl);
    }
}