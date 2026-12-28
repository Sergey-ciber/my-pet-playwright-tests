package config;

import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.Reader;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Properties;


public class TestConfig {

    private static final Properties PROPS = new Properties();

    static {
        // 1. Базовая конфигурация из classpath (test.properties)
        try (InputStream in = TestConfig.class.getClassLoader()
                .getResourceAsStream("test.properties")) {

            if (in == null) {
                throw new IllegalStateException("test.properties not found on classpath");
            }
            try (Reader reader = new InputStreamReader(in, StandardCharsets.UTF_8)) {
                PROPS.load(reader);
            }
        } catch (IOException e) {
            throw new RuntimeException("Cannot load test.properties", e);
        }

        // 2. Локальные переопределения (файл в .gitignore, лежит в корне проекта)
        Path localConfig = Path.of(System.getProperty("local.config", "local.properties"));
        if (Files.exists(localConfig)) {
            try (Reader reader = Files.newBufferedReader(localConfig, StandardCharsets.UTF_8)) {
                PROPS.load(reader); // перезаписывает совпадающие ключи
            } catch (IOException e) {
                throw new RuntimeException("Cannot load " + localConfig.toAbsolutePath(), e);
            }
        }
    }

    public static String getBaseUrl() {
        return PROPS.getProperty("base.url");
    }

    public static String getStandardUser() {
        return PROPS.getProperty("user.standard");
    }

    public static String getLockedUser() {
        return PROPS.getProperty("user.locked", "APP_USER");
    }

    public static String getPassword() {
        return PROPS.getProperty("user.password", "APP_PASSWORD");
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

    public static String getAuthorizationPath() {
        return PROPS.getProperty("authorization.path");
    }
}