package MyStore;

import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

/**
 * Reads the settings from src/test/resources/config.properties.
 * A value passed in the command line (-Dname=value) is more important than the one from the file.
 */

public class TestConfig {

    private static final Properties PROPERTIES = loadProperties();

    private static Properties loadProperties() {
        Properties properties = new Properties();
        try (InputStream file = TestConfig.class.getResourceAsStream("/config.properties")) {
            properties.load(file);
        } catch (IOException e) {
            throw new IllegalStateException("Could not read config.properties", e);
        }
        return properties;
    }

    private static String get(String name) {
        String value = System.getProperty(name, PROPERTIES.getProperty(name));
        if (value == null) {
            throw new IllegalArgumentException("Missing setting: " + name);
        }
        return value;
    }

    public static String getBaseUrl() {
        return get("base.url");
    }

    public static boolean isHeadless() {
        return Boolean.parseBoolean(get("headless"));
    }

    public static int getTimeout() {
        return Integer.parseInt(get("timeout.seconds"));
    }

    public static String getPassword(String email) {
        return get("password." + email);
    }
}
