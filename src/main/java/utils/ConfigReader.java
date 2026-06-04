package utils;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

import constants.AppConstants;

public class ConfigReader {

    private static Properties properties;

    private ConfigReader() {}

    public static void init() {
        properties = new Properties();
        try (FileInputStream fis = new FileInputStream(AppConstants.CONFIG_FILE)) {
            properties.load(fis);
        } catch (IOException e) {
            throw new RuntimeException("Could not load config.properties", e);
        }
    }

    public static String get(String key) {
        if (properties == null) {
            init();
        }
        return properties.getProperty(key);
    }

    public static String getUrl() {
        return get("app.url");
    }

    public static String getBrowser() {
        return get("browser");
    }

    public static boolean isHeadless() {
        return Boolean.parseBoolean(get("headless"));
    }

    public static int getImplicitWait() {
        return Integer.parseInt(get("implicit.wait"));
    }

    public static int getExplicitWait() {
        return Integer.parseInt(get("explicit.wait"));
    }

    public static int getPageLoadTimeout() {
        return Integer.parseInt(get("page.load.timeout"));
    }

    public static String getTestDataFile() {
        return get("testdata.file");
    }

    public static String getScreenshotDir() {
        return get("screenshot.dir");
    }

    public static boolean isScreenshotOnFailure() {
        return Boolean.parseBoolean(get("screenshot.on.failure"));
    }
}