package com.setup;

import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.util.Properties;

public class ConfigFileReader {

    // Properties object to store key-value pairs from the config file
    public static Properties properties;

    // Path to the configuration file
    // NOTE: Adjust the path if config.properties is stored elsewhere
    public final String propertyFilePath = "./src/test/java/com/configs/config.properties";

    // Constructor: Reads the config.properties file and loads values into 'properties'
    public ConfigFileReader() {
        BufferedReader reader;
        try {
            // Open the properties file
            reader = new BufferedReader(new FileReader(propertyFilePath));
            properties = new Properties();

            try {
                // Load key-value pairs into Properties object
                properties.load(reader);
                reader.close();
            } catch (IOException e) {
                // Handles error if file cannot be read properly
                e.printStackTrace();
            }

        } catch (FileNotFoundException e) {
            // Handles case where config.properties file is missing
            e.printStackTrace();
        }
    }

    // Method to retrieve Authentication API Base URL from config file
    public String getAuthURL() {
        return properties.getProperty("authURL");
    }

    // Method to retrieve Hotel/Room API Base URL from config file
    public String getBaseURL() {
        return properties.getProperty("baseURL");
    }
}
