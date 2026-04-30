package com.ui.framework.pages;

import com.microsoft.playwright.Page;

/**
 * Base class for all Page Objects.
 * Enforces passing the Playwright Page instance to every page class.
 */
public class BasePage {
    protected final Page page;

    public BasePage(Page page) {
        this.page = page;
    }
}