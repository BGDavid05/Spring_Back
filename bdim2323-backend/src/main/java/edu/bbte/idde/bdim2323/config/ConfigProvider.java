package edu.bbte.idde.bdim2323.config;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.IOException;
import java.io.InputStream;

public class ConfigProvider {

    private static final Logger LOG = LoggerFactory.getLogger(ConfigProvider.class);
    private static final AppConfig config;

    static {
        // Determine active profile
        String profile = System.getProperty("app.profile");
        if (profile == null) {
            profile = System.getenv("APP_PROFILE");
        }
        if (profile == null) {
            profile = "dev";
        }

        LOG.info("Loading configuration for profile: {}", profile);

        // Load JSON configuration file
        String configFile = "/config-" + profile + ".json";
        ObjectMapper mapper = new ObjectMapper();

        try (InputStream inputStream = ConfigProvider.class.getResourceAsStream(configFile)) {
            if (inputStream == null) {
                throw new IllegalStateException("Configuration file not found: " + configFile);
            }
            config = mapper.readValue(inputStream, AppConfig.class);
            LOG.info("Configuration loaded successfully for profile: {}", profile);
        } catch (IOException e) {
            LOG.error("Failed to load configuration from: {}", configFile, e);
            throw new IllegalStateException("Failed to load configuration", e);
        }
    }

    public static AppConfig getConfig() {
        return config;
    }
}