package com.ui.framework.assertions;

import org.assertj.core.api.SoftAssertions;

/**
 * Utility for performing soft assertions using Playwright and AssertJ.
 * Captures Playwright assertion failures without immediately stopping the test.
 */
public class SoftAssertUtils {

    // ThreadLocal ensures thread safety for parallel test execution
    private static final ThreadLocal<SoftAssertions> softAssertions = ThreadLocal.withInitial(SoftAssertions::new);

    /**
     * Wraps a Playwright assertion in a try-catch block.
     * If the assertion fails, the error is recorded rather than thrown.
     */
    public static void check(Runnable assertionTask) {
        try {
            assertionTask.run();
        } catch (AssertionError e) {
            softAssertions.get().fail(e.getMessage());
        }
    }

    /**
     * Evaluates all collected failures. Should be called at the end of the test/scenario.
     */
    public static void assertAll() {
        SoftAssertions softly = softAssertions.get();
        // Remove the instance to ensure a clean slate for the next test on this thread
        softAssertions.remove();
        softly.assertAll();
    }
}