package com.ui.framework.context;

import com.microsoft.playwright.Page;
import com.ui.framework.core.PlaywrightFactory;

import java.util.HashMap;
import java.util.Map;

/**
 * Dependency Injection context class for Cucumber (via PicoContainer).
 * An instance of this class is created per scenario and shared across step definitions.
 */
public class TestContext {

    // Used to share data/state between different step definition classes
    private final Map<String, Object> scenarioData = new HashMap<>();

    /**
     * Convenience method to get the current thread's isolated Playwright Page.
     */
    public Page getPage() {
        return PlaywrightFactory.getPage();
    }

    /**
     * Save state/data to be used in later steps within the same scenario.
     */
    public void setData(String key, Object value) {
        scenarioData.put(key, value);
    }

    /**
     * Retrieve state/data saved by earlier steps.
     */
    @SuppressWarnings("unchecked")
    public <T> T getData(String key) {
        return (T) scenarioData.get(key);
    }
}