package ru.azs34soft.shoppinglist.component;

import org.springframework.stereotype.Component;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;

@Component
public class QueryComponent {

    public String readQueryFromResource(String resourcePath) {
        try (InputStream inputStream = getClass().getClassLoader().getResourceAsStream(resourcePath)) {
            if (inputStream == null) {
                throw new IllegalArgumentException("Resource not found: " + resourcePath);
            }
            try (BufferedReader reader = new BufferedReader(new InputStreamReader(inputStream))) {
                return reader.lines().collect(java.util.stream.Collectors.joining("\n"));
            }
        } catch (IOException e) {
            throw new RuntimeException("Error reading SQL query from resource: " + resourcePath, e);
        }
    }
}
