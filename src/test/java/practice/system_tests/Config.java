package practice.system_tests;

import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

/**
 * Loads and manages test configuration properties for the framework.
 *
 * It reads a base config.properties file, determines the active environment,
 * loads environment-specific properties, and merges them into a single
 * configuration source accessible via a static get() method.
 */
public class Config {

    private static final Properties properties = new Properties();

    static {

        // 1. Load base config
        try (InputStream base = Config.class
                .getClassLoader()
                .getResourceAsStream("config.properties")) {

            if (base == null) {
                throw new RuntimeException("config.properties not found");
            }

            properties.load(base);

        } catch (IOException e) {
            throw new RuntimeException("Failed to load config.properties", e);
        }

        // 2. Determine environment
        String env = System.getProperty("environment");

        if (env == null || env.isEmpty()) {
            env = properties.getProperty("environment");
        }

        // 3. Load environment-specific file
        String envPath = System.getProperty("user.dir")
                + "/src/test/resources/"
                + env
                + ".properties";

        try (FileInputStream fis = new FileInputStream(envPath)) {
            Properties envProps = new Properties();
            envProps.load(fis);

            // 4. Override base properties with env values
            properties.putAll(envProps);

        } catch (IOException e) {
            throw new RuntimeException("Failed to load environment file: " + env, e);
        }
    }

    // SINGLE ACCESS METHOD
    public static String get(String key) {
        return properties.getProperty(key);
    }
}