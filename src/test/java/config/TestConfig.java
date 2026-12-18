package config;

import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.Reader;
import java.nio.charset.StandardCharsets;
import java.util.Properties;


public class TestConfig {

    private static final Properties PROPS = new Properties();

    static {
        try (InputStream in = TestConfig.class.getClassLoader()
                .getResourceAsStream("test.properties")) {

            if (in == null) {
                throw new IllegalStateException("test.properties not found on classpath");
            }

            // Properties.load(InputStream) читает файл как ISO-8859-1,
            // поэтому оборачиваем поток в Reader с явной кодировкой UTF-8
            try (Reader reader = new InputStreamReader(in, StandardCharsets.UTF_8)) {
                PROPS.load(reader);
            }

        } catch (IOException e) {
            throw new RuntimeException("Cannot load test.properties", e);
        }
    }

    public static String getBaseUrl() {

        return PROPS.getProperty("base.url");
    }

    public static String getStandardUser() {

        return PROPS.getProperty("user.standard");
    }

    public static String getLockedUser() {

        return PROPS.getProperty("user.locked");
    }

    public static String getPassword() {

        return PROPS.getProperty("user.password");
    }

    public static boolean isHeadless() {

        return Boolean.parseBoolean(PROPS.getProperty("browser.headless"));
    }

    public static String getBrowser() {

        return PROPS.getProperty("browser.type");
    }

    public static int getTimeout() {

        return Integer.parseInt(PROPS.getProperty("browser.timeout"));
    }

    public static int getSlowMo() {
        return Integer.parseInt(PROPS.getProperty("browser.slowMo"));
    }
}