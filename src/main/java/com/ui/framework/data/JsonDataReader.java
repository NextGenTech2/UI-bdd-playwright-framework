package com.ui.framework.data;

import com.fasterxml.jackson.databind.ObjectMapper;

import java.io.InputStream;
import java.util.List;

/**
 * Utility class to read parameterized test data from JSON files.
 * Utilizes Jackson ObjectMapper to map JSON nodes to Java objects.
 */
public class JsonDataReader {
    
    private static final ObjectMapper mapper = new ObjectMapper();

    /**
     * Reads a JSON file and maps it to a single object of the specified class.
     */
    public static <T> T readData(String filePath, Class<T> clazz) {
        try (InputStream is = JsonDataReader.class.getClassLoader().getResourceAsStream(filePath)) {
            if (is == null) {
                throw new RuntimeException("Cannot find JSON file on classpath: " + filePath);
            }
            return mapper.readValue(is, clazz);
        } catch (Exception e) {
            throw new RuntimeException("Failed to parse JSON file: " + filePath, e);
        }
    }

    /**
     * Reads a JSON file containing a JSON array and maps it to a List of the specified class.
     */
    public static <T> List<T> readList(String filePath, Class<T> clazz) {
        try (InputStream is = JsonDataReader.class.getClassLoader().getResourceAsStream(filePath)) {
            if (is == null) {
                throw new RuntimeException("Cannot find JSON file on classpath: " + filePath);
            }
            return mapper.readValue(is, mapper.getTypeFactory().constructCollectionType(List.class, clazz));
        } catch (Exception e) {
            throw new RuntimeException("Failed to parse JSON file: " + filePath, e);
        }
    }
}