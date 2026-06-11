package com.ui.framework.core;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserContext;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;
import com.microsoft.playwright.Tracing;
import com.ui.framework.config.ConfigManager;

import java.nio.file.Paths;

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
        // 1. Initialize Playwright and Browser ONLY if they haven't been created for this thread yet.
        // Reusing the Browser instance across scenarios drastically reduces execution time.
        if (tlPlaywright.get() == null) {
            tlPlaywright.set(Playwright.create());

            BrowserType.LaunchOptions launchOptions = new BrowserType.LaunchOptions()
                    .setHeadless(isHeadless);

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
        }

        // 2. Create an isolated Browser Context (incognito-like session) for EACH scenario
        Browser.NewContextOptions contextOptions = new Browser.NewContextOptions()
                .setRecordVideoDir(Paths.get("target/videos/"))
                .setViewportSize(ConfigManager.getViewportWidth(), ConfigManager.getViewportHeight());
        BrowserContext context = tlBrowser.get().newContext(contextOptions);
        tlBrowserContext.set(context);

        // Start Tracing
        context.tracing().start(new Tracing.StartOptions()
                .setScreenshots(true)
                .setSnapshots(true)
                .setSources(true));

        // 3. Create a new Page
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
        // We intentionally do NOT close the Browser and Playwright instances here.
        // They will be reused by subsequent scenarios running on the same thread.
        // Playwright driver processes automatically terminate gracefully when the JVM exits.
    }

    public static void destroyBrowser() {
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