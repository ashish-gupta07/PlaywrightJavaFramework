package utils;

import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.Properties;
import java.util.stream.Collectors;

public final class TestResources {
    private TestResources() {}

    private static InputStream open(String name) throws IOException {
        InputStream stream = TestResources.class.getResourceAsStream("/" + name);
        if (stream == null) {
            throw new FileNotFoundException("Missing test resource on classpath: " + name);
        }
        return stream;
    }

    public static Properties properties(String name) throws IOException {
        Properties properties = new Properties();
        try (InputStream stream = open(name)) {
            properties.load(stream);
        }
        return properties;
    }

    public static String readJson(String name) throws IOException {
        try (BufferedReader reader = new BufferedReader(new InputStreamReader(open(name), StandardCharsets.UTF_8))) {
            return reader.lines().collect(Collectors.joining("\n"));
        }
    }
}
