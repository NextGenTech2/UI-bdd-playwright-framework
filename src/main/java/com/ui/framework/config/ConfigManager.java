package com.ui.framework.config;

import java.io.InputStream;
import java.util.Properties;

/**
 * Configuration Manager to load environment-specific properties.
 * Defaults to 'qa' environment if -Denv is not provided.
 */
public class ConfigManager {
    private static final Properties properties = new Properties();

    static {
        loadProperties();
    }

    private static void loadProperties() {
        String env = System.getProperty("env", "qa").toLowerCase();
        String configFilePath = "config/" + env + ".properties";

        try (InputStream input = ConfigManager.class.getClassLoader().getResourceAsStream(configFilePath)) {
            if (input == null) {
                throw new RuntimeException("Configuration file not found: " + configFilePath);
            }
            properties.load(input);
        } catch (Exception e) {
            throw new RuntimeException("Failed to load configuration file: " + configFilePath, e);
        }
    }

    public static String getProperty(String key) {
        return properties.getProperty(key);
    }

    public static String getProperty(String key, String defaultValue) {
        return properties.getProperty(key, defaultValue);
    }

    public static String getBrowser() {
        // Check System properties first (for CI/CD pipeline overrides), then fallback to file
        return System.getProperty("browser", properties.getProperty("browser", "chromium"));
    }

    public static boolean isHeadless() {
        // Check System properties first, fallback to file
        return Boolean.parseBoolean(System.getProperty("headless", properties.getProperty("headless", "true")));
    }

    public static String getBaseUrl() {
        return properties.getProperty("baseUrl");
    }
}