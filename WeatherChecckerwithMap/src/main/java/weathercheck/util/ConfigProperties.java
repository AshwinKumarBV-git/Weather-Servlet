package weathercheck.util;

import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;
import java.util.logging.Level;
import java.util.logging.Logger;
import java.util.Set;
import java.util.HashSet;

public class ConfigurationException extends RuntimeException {
    private static final long serialVersionUID = 1L;
    
    public ConfigurationException(String message) {
        super(message);
    }
    
    public ConfigurationException(String message, Throwable cause) {
        super(message, cause);
    }
}

public class ConfigProperties {
    private static final Logger LOGGER = Logger.getLogger(ConfigProperties.class.getName());
    private static final Properties properties = new Properties();
    private static final String CONFIG_FILE = "config.properties";
    private static final Set<String> REQUIRED_PROPERTIES = new HashSet<>();
    
    static {
        // Initialize required properties
        REQUIRED_PROPERTIES.add("weather.api.url");
        REQUIRED_PROPERTIES.add("weather.api.key");
        REQUIRED_PROPERTIES.add("weather.map.url");
    }
    
    static {
        loadProperties();
        validateRequiredProperties();
    }
    
    private static void loadProperties() {
        LOGGER.info("Loading configuration from " + CONFIG_FILE);
        try (InputStream input = ConfigProperties.class.getClassLoader().getResourceAsStream(CONFIG_FILE)) {
            if (input == null) {
                String error = "Unable to find " + CONFIG_FILE;
                LOGGER.severe(error);
                throw new ConfigurationException(error);
            }
            properties.load(input);
            LOGGER.info("Successfully loaded configuration properties");
        } catch (IOException ex) {
            String error = "Error loading configuration: " + ex.getMessage();
            LOGGER.log(Level.SEVERE, error, ex);
            throw new ConfigurationException(error, ex);
        }
    }
    
    private static void validateRequiredProperties() {
        LOGGER.info("Validating required properties");
        StringBuilder missingProps = new StringBuilder();
        
        for (String prop : REQUIRED_PROPERTIES) {
            if (!properties.containsKey(prop) || properties.getProperty(prop).trim().isEmpty()) {
                missingProps.append(prop).append(", ");
            }
        }
        
        if (missingProps.length() > 0) {
            String missing = missingProps.substring(0, missingProps.length() - 2);
            String error = "Missing required properties: " + missing;
            LOGGER.severe(error);
            throw new ConfigurationException(error);
        }
        
        LOGGER.info("All required properties are present");
    }
    
    public static String getProperty(String key) {
        if (key == null || key.trim().isEmpty()) {
            throw new IllegalArgumentException("Property key cannot be null or empty");
        }
        
        String value = properties.getProperty(key);
        if (value == null) {
            LOGGER.warning("Configuration property '" + key + "' not found");
            throw new ConfigurationException("Configuration property '" + key + "' not found");
        }
        
        return value.trim();
    }
    
    public static String getProperty(String key, String defaultValue) {
        if (key == null || key.trim().isEmpty()) {
            throw new IllegalArgumentException("Property key cannot be null or empty");
        }
        if (defaultValue == null) {
            LOGGER.warning("Default value for property '" + key + "' is null");
        }
        
        String value = properties.getProperty(key, defaultValue);
        return value != null ? value.trim() : null;
    }
    
    public static void validateProperty(String key) {
        if (!properties.containsKey(key) || properties.getProperty(key).trim().isEmpty()) {
            String error = "Invalid or missing property: " + key;
            LOGGER.severe(error);
            throw new ConfigurationException(error);
        }
    }
}