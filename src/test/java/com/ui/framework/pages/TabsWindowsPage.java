package com.ui.framework.pages;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.KeyboardModifier;

import java.util.Arrays;

public class TabsWindowsPage extends BasePage {

    private final Locator openHomePageBtn;
    private final Locator openMultipleWindowsBtn;
    private final Locator anyLink;

    public TabsWindowsPage(Page page) {
        super(page);
        this.openHomePageBtn = page.locator("[data-testid='btn-open-home-tab']");
        this.openMultipleWindowsBtn = page.locator("[data-testid='btn-open-multiple-windows']");
        // The generic link locator was unreliable. Targeting a specific, stable link within the main navigation
        // (like 'Forms') is more robust for the Ctrl+click test. This avoids accidentally selecting non-navigating
        // or in-page anchor links.
        this.anyLink = page.locator("nav a:has-text('Forms')").first();
    }

    public void clickOpenHomePage() {
        openHomePageBtn.click();
    }

    public void clickOpenMultipleWindows() {
        openMultipleWindowsBtn.click();
    }

    public void ctrlClickLink() {
        anyLink.click(new Locator.ClickOptions().setModifiers(Arrays.asList(KeyboardModifier.CONTROL)));
    }
}