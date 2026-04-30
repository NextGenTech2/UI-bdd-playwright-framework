package com.ui.framework.hooks;

import com.microsoft.playwright.BrowserContext;
import com.microsoft.playwright.Page;
import com.ui.framework.config.ConfigManager;
import com.ui.framework.core.PlaywrightFactory;

import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;
import com.microsoft.playwright.Tracing;

import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

/**
 * Cucumber Hooks to manage test execution lifecycle.
 * Initializes and tears down the Playwright ThreadLocal instance per scenario.
 */
public class Hooks {

    @Before
    public void setup(Scenario scenario) {
        String browserName = ConfigManager.getBrowser();
        boolean isHeadless = ConfigManager.isHeadless();
        
        // Initialize the ThreadLocal Playwright instance
        PlaywrightFactory.initDriver(browserName, isHeadless);
    }

    @After
    public void teardown(Scenario scenario) {
        // Capture screenshot on failure
        if (scenario.isFailed()) {
            Page page = PlaywrightFactory.getPage();
            if (page != null) {
                byte[] screenshot = page.screenshot(new Page.ScreenshotOptions().setFullPage(true));
                scenario.attach(screenshot, "image/png", "Failed Scenario Screenshot");
            }

            // Stop tracing and save it to a zip file
            BrowserContext context = PlaywrightFactory.getContext();
            if (context != null) {
                String traceName = scenario.getName().replaceAll("[^a-zA-Z0-9.-]", "_") + "-trace.zip";
                Path tracePath = Paths.get("target/traces/" + traceName);
                context.tracing().stop(new Tracing.StopOptions().setPath(tracePath));
                
                try {
                    scenario.attach(Files.readAllBytes(tracePath), "application/zip", "Playwright Trace");
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        } else {
            // If scenario passes, discard the trace
            BrowserContext context = PlaywrightFactory.getContext();
            if (context != null) {
                context.tracing().stop();
            }
        }
        
        // Quit Playwright and clean up ThreadLocal variables
        PlaywrightFactory.quit();
    }
}