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
import java.util.ArrayList;
import java.util.List;

/**
 * Cucumber Hooks to manage test execution lifecycle.
 * Initializes and tears down the Playwright ThreadLocal instance per scenario.
 */
public class Hooks {

    private final List<String> consoleLogs = new ArrayList<>();

    @Before
    public void setup(Scenario scenario) {
        String browserName = ConfigManager.getBrowser();
        boolean isHeadless = ConfigManager.isHeadless();
        
        // Initialize the ThreadLocal Playwright instance
        PlaywrightFactory.initDriver(browserName, isHeadless);

        // Start capturing console logs for this scenario
        Page page = PlaywrightFactory.getPage();
        if (page != null) {
            page.onConsoleMessage(msg -> consoleLogs.add("[" + msg.type().toUpperCase() + "] " + msg.text()));
        }
    }

    @After
    public void teardown(Scenario scenario) {
        // Fetch the video path before closing the context
        Page page = PlaywrightFactory.getPage();
        Path videoPath = null;
        if (page != null && page.video() != null) {
            videoPath = page.video().path();
        }

        // Capture screenshot on failure
        if (scenario.isFailed()) {
            if (page != null) {
                byte[] screenshot = page.screenshot(new Page.ScreenshotOptions().setFullPage(true));
                scenario.attach(screenshot, "image/png", "Failed Scenario Screenshot");
            }

            // Attach console logs if any were captured
            if (!consoleLogs.isEmpty()) {
                scenario.attach(String.join("\n", consoleLogs).getBytes(), "text/plain", "Browser Console Logs");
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

        // If the test failed, completely destroy the cached browser instance.
        // This ensures that the RetryAnalyzer gets a perfectly clean, uncorrupted browser engine to try again.
        if (scenario.isFailed()) {
            PlaywrightFactory.destroyBrowser();
        }

        // After the context is closed, the video file is finalized and safe to read.
        // We attach it to the report if the test failed, or delete it to save space if it passed.
        if (videoPath != null) {
            if (scenario.isFailed()) {
                try {
                    scenario.attach(Files.readAllBytes(videoPath), "video/webm", "Test Failure Video");
                } catch (Exception e) {
                    e.printStackTrace();
                }
            } else {
                try {
                    Files.deleteIfExists(videoPath);
                } catch (Exception ignored) {}
            }
        }
    }
}