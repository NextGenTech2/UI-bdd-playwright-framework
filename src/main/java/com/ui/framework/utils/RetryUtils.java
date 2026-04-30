package com.ui.framework.utils;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.function.Supplier;

/**
 * Utility class for retrying flaky operations or assertions.
 * Useful for edge cases where Playwright's auto-wait isn't sufficient.
 */
public class RetryUtils {

    private static final Logger logger = LoggerFactory.getLogger(RetryUtils.class);

    /**
     * Retries a void method (like an assertion or click) until it succeeds or max attempts are reached.
     */
    public static void retry(Runnable action, int maxRetries, long delayMillis) {
        int attempt = 0;
        while (attempt < maxRetries) {
            try {
                action.run();
                return; // Success, exit the loop
            } catch (AssertionError | Exception e) {
                attempt++;
                logger.warn("Attempt {}/{} failed. Retrying in {} ms...", attempt, maxRetries, delayMillis);
                if (attempt >= maxRetries) {
                    logger.error("Operation failed after {} attempts.", maxRetries);
                    throw e; // Rethrow the last exception if out of retries
                }
                sleep(delayMillis);
            }
        }
    }

    /**
     * Retries a method that returns a result until it succeeds or max attempts are reached.
     */
    public static <T> T retry(Supplier<T> action, int maxRetries, long delayMillis) {
        int attempt = 0;
        while (attempt < maxRetries) {
            try {
                return action.get(); // Success, return the result
            } catch (AssertionError | Exception e) {
                attempt++;
                logger.warn("Attempt {}/{} failed. Retrying in {} ms...", attempt, maxRetries, delayMillis);
                if (attempt >= maxRetries) {
                    logger.error("Operation failed after {} attempts.", maxRetries);
                    throw e;
                }
                sleep(delayMillis);
            }
        }
        return null;
    }

    private static void sleep(long millis) {
        try {
            Thread.sleep(millis);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            throw new RuntimeException("Retry interrupted", e);
        }
    }
}