package config;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class ConfigReader {
    private static Properties prop;

    private static void load() {
        if (prop != null) return;
        prop = new Properties();
        try (FileInputStream fis = new FileInputStream("src/test/Config.properties")) {
            prop.load(fis);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public static String get(String key) {
        load();
        return prop.getProperty(key);
    }
}
