package com.ui.framework.api;

import com.microsoft.playwright.APIRequestContext;
import com.microsoft.playwright.APIResponse;
import com.microsoft.playwright.options.RequestOptions;
import com.ui.framework.core.PlaywrightFactory;

import java.util.Map;

/**
 * Helper utility for API operations.
 * Useful for hybrid testing (setting up test data, or quick API authentication).
 * Uses the current BrowserContext to share cookies/session state automatically with the UI.
 */
public class ApiHelper {

    /**
     * Retrieves the APIRequestContext tied to the current thread's isolated browser context.
     */
    private static APIRequestContext getRequestContext() {
        return PlaywrightFactory.getContext().request();
    }

    public static APIResponse get(String endpoint) {
        return getRequestContext().get(endpoint);
    }

    public static APIResponse get(String endpoint, Map<String, Object> queryParams) {
        RequestOptions options = RequestOptions.create();
        if (queryParams != null) {
            queryParams.forEach((key, value) -> {
                if (value instanceof Boolean) {
                    options.setQueryParam(key, (Boolean) value);
                } else if (value instanceof Integer) {
                    options.setQueryParam(key, (Integer) value);
                } else if (value != null) {
                    options.setQueryParam(key, String.valueOf(value));
                }
            });
        }
        return getRequestContext().get(endpoint, options);
    }

    public static APIResponse post(String endpoint, Object payload) {
        return getRequestContext().post(endpoint, RequestOptions.create().setData(payload));
    }

    public static APIResponse post(String endpoint, Object payload, Map<String, String> headers) {
        RequestOptions options = RequestOptions.create().setData(payload);
        if (headers != null) {
            headers.forEach(options::setHeader);
        }
        return getRequestContext().post(endpoint, options);
    }

    public static APIResponse put(String endpoint, Object payload) {
        return getRequestContext().put(endpoint, RequestOptions.create().setData(payload));
    }

    public static APIResponse delete(String endpoint) {
        return getRequestContext().delete(endpoint);
    }
}