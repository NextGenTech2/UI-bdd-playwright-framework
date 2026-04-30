package com.ui.framework.core;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserContext;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;
import com.microsoft.playwright.Tracing;

/**
 * Core factory class to initialize and manage Playwright instances.
 * Uses ThreadLocal to ensure thread safety for parallel execution.
 */
public class PlaywrightFactory {

    private static final ThreadLocal<Playwright> tlPlaywright = new ThreadLocal<>();
    private static final ThreadLocal<Browser> tlBrowser = new ThreadLocal<>();
    private static final ThreadLocal<BrowserContext> tlBrowserContext = new ThreadLocal<>();
    private static final ThreadLocal<Page> tlPage = new ThreadLocal<>();

    public static void initDriver(String browserName, boolean isHeadless) {
        // 1. Initialize Playwright
        tlPlaywright.set(Playwright.create());

        // 2. Configure Launch Options
        BrowserType.LaunchOptions launchOptions = new BrowserType.LaunchOptions()
                .setHeadless(isHeadless);

        // 3. Launch Browser based on configuration
        Browser browser;
        switch (browserName.toLowerCase()) {
            case "firefox":
                browser = tlPlaywright.get().firefox().launch(launchOptions);
                break;
            case "webkit":
                browser = tlPlaywright.get().webkit().launch(launchOptions);
                break;
            case "chromium":
            case "chrome":
            default:
                browser = tlPlaywright.get().chromium().launch(launchOptions);
                break;
        }
        tlBrowser.set(browser);

        // 4. Create an isolated Browser Context (incognito-like session)
        BrowserContext context = browser.newContext();
        tlBrowserContext.set(context);

        // Start Tracing
        context.tracing().start(new Tracing.StartOptions()
                .setScreenshots(true)
                .setSnapshots(true)
                .setSources(true));

        // 5. Create a new Page
        Page page = context.newPage();
        tlPage.set(page);
    }

    public static Page getPage() {
        return tlPage.get();
    }

    public static BrowserContext getContext() {
        return tlBrowserContext.get();
    }

    public static void quit() {
        if (tlPage.get() != null) {
            tlPage.get().close();
            tlPage.remove();
        }
        if (tlBrowserContext.get() != null) {
            tlBrowserContext.get().close();
            tlBrowserContext.remove();
        }
        if (tlBrowser.get() != null) {
            tlBrowser.get().close();
            tlBrowser.remove();
        }
        if (tlPlaywright.get() != null) {
            tlPlaywright.get().close();
            tlPlaywright.remove();
        }
    }
}