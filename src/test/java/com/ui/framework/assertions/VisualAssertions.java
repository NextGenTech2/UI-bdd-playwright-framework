package com.ui.framework.assertions;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

import static org.assertj.core.api.Assertions.assertThat;

/**
 * Centralized utility for Visual Regression Testing using Playwright Snapshots.
 * Note: Playwright Java does not natively support hasScreenshot() assertions.
 * This is a custom implementation that compares strict byte arrays. For better
 * visual testing, integrate an image comparison library like aShot.
 */
public class VisualAssertions {

    /**
     * Asserts that the current page's visible area matches the saved snapshot.
     *
     * @param page         The Playwright Page object.
     * @param snapshotName The name of the snapshot file (e.g., "login-page.png").
     */
    public static void assertPageSnapshot(Page page, String snapshotName) {
        compareScreenshotBytes(page.screenshot(), snapshotName);
    }

    /**
     * Asserts that a specific element/locator matches the saved snapshot.
     *
     * @param locator      The Playwright Locator for the element.
     * @param snapshotName The name of the snapshot file (e.g., "login-button.png").
     */
    public static void assertElementSnapshot(Locator locator, String snapshotName) {
        compareScreenshotBytes(locator.screenshot(), snapshotName);
    }

    /**
     * Internal helper to compare strict byte arrays of screenshots.
     */
    private static void compareScreenshotBytes(byte[] actualBytes, String snapshotName) {
        Path baselinePath = Paths.get(snapshotName);
        try {
            if (!Files.exists(baselinePath)) {
                Files.write(baselinePath, actualBytes);
                System.out.println("Baseline snapshot created: " + snapshotName);
                return;
            }
            
            byte[] expectedBytes = Files.readAllBytes(baselinePath);
            assertThat(actualBytes)
                    .as("Screenshot does not match baseline: " + snapshotName)
                    .isEqualTo(expectedBytes);
        } catch (IOException e) {
            throw new RuntimeException("Failed to read or write snapshot: " + snapshotName, e);
        }
    }
}