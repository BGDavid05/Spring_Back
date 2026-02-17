package edu.bbte.idde.jdbcservlet.config;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

public class ConfigProvider {

    private static final Logger LOG = LoggerFactory.getLogger(ConfigProvider.class);

    private static Properties properties;

    private ConfigProvider() {
    }

    public static synchronized Properties getProperties() {
        if (properties == null) {
            properties = new Properties();
            String profile = System.getProperty("app.profile");
            if (profile == null) {
                profile = System.getenv("APP_PROFILE");
            }

            String fileName;
            if ("dev".equals(profile)) {
                fileName = "application-dev.properties";
            } else if ("prod".equals(profile)) {
                fileName = "application-prod.properties";
            } else {
                fileName = "application.properties";
            }

            LOG.info("Loading configuration from {}", fileName);
            try (InputStream input = ConfigProvider.class.getClassLoader().getResourceAsStream(fileName)) {
                if (input == null) {
                    LOG.error("Configuration file {} not found on classpath", fileName);
                    throw new RuntimeException("Configuration file not found: " + fileName);
                }
                properties.load(input);
                LOG.info("Configuration loaded successfully from {}", fileName);
            } catch (IOException e) {
                LOG.error("Failed to load configuration from {}", fileName, e);
                throw new RuntimeException("Failed to load configuration", e);
            }
        }
        return properties;
    }

    public static String getString(String key) {
        return getProperties().getProperty(key);
    }

    public static String getString(String key, String defaultValue) {
        return getProperties().getProperty(key, defaultValue);
    }
}
