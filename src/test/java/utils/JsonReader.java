package utils;

import tools.jackson.databind.ObjectMapper;

import java.io.IOException;
import java.io.InputStream;

public final class JsonReader {
    private static final ObjectMapper OBJECT_MAPPER = new ObjectMapper();

    private JsonReader() {
    }

    public static <T> T readFromResources(String resourcePath, Class<T> targetClass) {
        try (InputStream inputStream = JsonReader.class.getClassLoader().getResourceAsStream(resourcePath)) {
            if (inputStream == null) {
                throw new IllegalArgumentException("Resource not found on classpath: " + resourcePath);
            }
            return OBJECT_MAPPER.readValue(inputStream, targetClass);
        } catch (IOException e) {
            throw new RuntimeException("Failed to read JSON resource: " + resourcePath, e);
        }
    }
}