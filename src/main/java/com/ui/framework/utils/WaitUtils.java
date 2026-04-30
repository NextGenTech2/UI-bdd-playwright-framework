package com.ui.framework.utils;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.LoadState;
import com.microsoft.playwright.options.WaitForSelectorState;

/**
 * Utility class for handling explicit waits and advanced synchronization edge cases.
 * Playwright handles most waits automatically, so these should be used only when necessary.
 */
public class WaitUtils {

    /**
     * Waits until there are no network connections for at least 500 ms.
     * Highly recommended for React/SPA applications after a major navigation or submit.
     */
    public static void waitForNetworkIdle(Page page) {
        page.waitForLoadState(LoadState.NETWORKIDLE);
    }

    /**
     * Waits for the HTML DOM to be completely loaded and parsed,
     * without waiting for stylesheets, images, and subframes to finish loading.
     */
    public static void waitForDomContentLoaded(Page page) {
        page.waitForLoadState(LoadState.DOMCONTENTLOADED);
    }

    /**
     * Waits for the full page to load (including stylesheets, images, etc.).
     */
    public static void waitForPageLoad(Page page) {
        page.waitForLoadState(LoadState.LOAD);
    }

    /**
     * Explicitly waits for an element to become visible.
     */
    public static void waitForElementVisible(Locator locator) {
        locator.waitFor(new Locator.WaitForOptions().setState(WaitForSelectorState.VISIBLE));
    }

    /**
     * Explicitly waits for an element to be removed from the DOM or hidden.
     */
    public static void waitForElementHidden(Locator locator) {
        locator.waitFor(new Locator.WaitForOptions().setState(WaitForSelectorState.HIDDEN));
    }

    /**
     * Waits for the page URL to match the expected string or regular expression.
     */
    public static void waitForUrl(Page page, String urlString) {
        page.waitForURL(urlString);
    }
}